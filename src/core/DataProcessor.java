package core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DataProcessor {

    public static List<Integer> processData(List<Integer> list) {
        List<Integer> sorted = new ArrayList<>(list);
        Collections.sort(sorted);

        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).equals(sorted.get(i))) {
                result.add(list.get(i));
            }
        }
        return result;
    }

    public static String[] processPipeline(String[] input) {
        // 1. Строки → числа
        List<Integer> numbers = new ArrayList<>();
        for (String s : input) {
            try {
                numbers.add(Integer.parseInt(s.trim()));
            } catch (NumberFormatException e) {
                // пропускаем некорректные строки
            }
        }

        // 2. Обработка
        List<Integer> result = processData(numbers);

        // 3. Числа → строки
        String[] output = new String[result.size()];
        for (int i = 0; i < result.size(); i++) {
            output[i] = String.valueOf(result.get(i));
        }
        return output;
    }
}