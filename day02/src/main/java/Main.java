import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Map;

public class Main {

	private static final Map<String, Integer> stations = Map.of(
		"r", 1,
		"o", 2,
		"y", 3,
		"g", 4,
		"b", 5,
		"v", 6
	);

	public static void main(String[] args) {
		String program = readInput(); // In separate method to make part two easier to impl
		if (System.getenv("PART2") != null) {
			program = optimizeInput(program);
		}

		int currentDistance = 0;
		String currentStation = "r";

		for (char station : program.toCharArray()) {
			Integer i = stations.get(String.valueOf(station));
			currentDistance += (i - stations.get(currentStation) + 5) % 6 + 1;
			currentStation = String.valueOf(station);
		}

		System.out.println(currentDistance);
	}

	private static String optimizeInput(String input) {
		StringBuilder sorted = new StringBuilder();
		for (char c : "rvbgyo".toCharArray()) {
			for (char x : input.toCharArray()) {
				if (x == c) sorted.append(x);
			}
		}
		return sorted.toString();
	}

	private static String readInput() {
		InputStream in = Main.class.getClassLoader().getResourceAsStream("input");
		if (in == null) {
			throw new RuntimeException("bruv");
		}
		try (BufferedReader reader = new BufferedReader(
			new InputStreamReader(in, StandardCharsets.UTF_8))) {
			return reader.readLine();
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
	}

}
