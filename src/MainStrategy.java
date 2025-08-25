public class MainStrategy {
    public static void main(String[] args) {
        // Default to JSON; allow "csv" via args[0]
        String fmt = (args.length > 0) ? args[0] : "json";

        SerializerStrategy strategy = fmt.equalsIgnoreCase("csv")
                ? new CsvSerializerStrategy()
                : new JsonSerializerStrategy();

        DataExporterStrategy exporter = new DataExporterStrategy(strategy);
        exporter.export();
    }
}
