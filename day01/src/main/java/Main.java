import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

public class Main {

	private static final Map<Integer, Integer> map = new HashMap<>();

	public static void main(String[] args) {
		readInput();

		Comparator<Map.Entry<Integer, Integer>> byCount = Map.Entry.comparingByValue();

		int result = map.entrySet().stream()
			.sorted(System.getenv("PART2") != null ? byCount : byCount.reversed())
			.limit(3)
			.mapToInt(Map.Entry::getKey)
			.reduce(1, (a, b) -> a * b);

		System.out.println(result);
	}

	private static void readInput() {
		InputStream in = Main.class.getClassLoader().getResourceAsStream("input");
		if (in == null) {
			throw new RuntimeException("bruv");
		}

		try (BufferedReader reader = new BufferedReader(
			new InputStreamReader(in, StandardCharsets.UTF_8))) {
			String line;

			while ((line = reader.readLine()) != null) {
				addNumber(Integer.parseInt(line));
			}

		} catch (IOException e) {
			throw new RuntimeException(e);
		}
	}

	private static void addNumber(int number) {
		if (map.containsKey(number)) {
			map.put(number, map.get(number) + 1);
		} else {
			map.put(number, 1);
		}
	}

}
