package console;

import core.DataProcessor;
import core.FileUtils;
import models.InputArgs;

public class ConsoleApp {

    public static void main(String[] args) throws Exception {
        InputArgs inputArgs = new InputArgs(args);

        if (!inputArgs.isValid()) {
            System.out.println("Использование: java -jar app.jar -i input.txt [-o output.txt]");
            return;
        }

        String[] input = FileUtils.readLines(inputArgs.getInputFile());
        String[] result = DataProcessor.processPipeline(input);

        System.out.println("Результат:");
        for (String s : result) {
            System.out.println(s);
        }

        if (inputArgs.getOutputFile() != null) {
            FileUtils.writeLines(inputArgs.getOutputFile(), result);
            System.out.println("Сохранено в: " + inputArgs.getOutputFile());
        }
    }
}