package application;

import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class Repository {

	private static String connectionString = "jdbc:sqlite:mmbossdb.sqlite";
	
	public static ArrayList<Game> SelectGames(int seriesId) {
		ArrayList<Game> results = new ArrayList<>();
		var sql = "SELECT Id, Name, ReleaseYr, Platform FROM Games WHERE SeriesId = " + seriesId;
		try (var rs = ExecuteQuery(sql)) {
			while (rs.next()) {
				results.add(
					new Game(
							rs.getInt("Id"),
							rs.getString("Name"),
							rs.getInt("ReleaseYr"),
							rs.getString("Platform"),
							seriesId
					)
				);
			}
		}catch (SQLException e) {
			System.err.println(e.getMessage());
		}
		return results;
	}
	
	public static ArrayList<Boss> SelectBosses(int gameId) {
		ArrayList<Boss> results = new ArrayList<>();
		var sql = "SELECT Id, Name, WeaknessBossId, Weapon FROM Bosses WHERE GameId = " + gameId;
		try(var rs = ExecuteQuery(sql)){
			while (rs.next()) {
				results.add(
						new Boss(
								rs.getInt("Id"),
								rs.getString("Name"),
								rs.getString("Weapon"),
								rs.getInt("WeaknessBossId"),
								gameId
						)
				);
				results.sort((Boss b1, Boss b2) -> Integer.compare(b1.id, b2.id));
			}
			for(Boss b : results) {
				b.weaknessBoss = results.get(b.weaknessBossId-1);
			}
		}catch (SQLException e) {
			System.err.println(e.getMessage());
		}
		return results;
	}
	
	public static ResultSet ExecuteQuery(String sqlQuery) throws SQLException {
		var conn = DriverManager.getConnection(connectionString);
		var stmt = conn.createStatement();
		var rs = stmt.executeQuery(sqlQuery);
			
		return rs;
	}
}
