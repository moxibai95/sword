package org.example.llm;

public class ArkChatDemo {

    public static void main(String[] args) {
        String apiKey = System.getenv("ARK_API_KEY");
        String model = System.getenv("ARK_MODEL");
        String prompt = "用 Java 写一个快速排序，并附上简短说明";

        if (args.length >= 1 && !args[0].isEmpty()) apiKey = args[0];
        if (args.length >= 2 && !args[1].isEmpty()) model = args[1];
        if (args.length >= 3) {
            StringBuilder sb = new StringBuilder(args[2]);
            for (int i = 3; i < args.length; i++) sb.append(' ').append(args[i]);
            prompt = sb.toString();
        }

        if (apiKey == null || apiKey.isEmpty() || model == null || model.isEmpty()) {
            System.err.println("Missing apiKey/model. Set ARK_API_KEY and ARK_MODEL env vars, "
                    + "or pass them as args: <apiKey> <model> [prompt...]");
            System.exit(1);
        }

        ArkChatClient client = new ArkChatClient(apiKey, model);
        try {
            String reply = client.chat(prompt);
            System.out.println(reply);
        } finally {
            client.shutdown();
        }
    }
}
