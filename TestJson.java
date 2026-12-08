public class TestJson {
    public static void main(String[] args) {
        String json = "{\"name\":\"Alice\",\"email\":\"alice@example.com\",\"password\":\"pass123\"}";
        System.out.println("name=" + extractValue(json, "name"));
        System.out.println("email=" + extractValue(json, "email"));
        System.out.println("password=" + extractValue(json, "password"));
    }

    static String extractValue(String json, String key) {
        if (json == null || json.isBlank()) {
            return "";
        }

        String searchKey = "\"" + key + "\"";
        int keyIndex = json.indexOf(searchKey);
        if (keyIndex == -1) {
            return "";
        }

        int colonIndex = json.indexOf(':', keyIndex + searchKey.length());
        if (colonIndex == -1) {
            return "";
        }

        int valueStart = json.indexOf('"', colonIndex + 1);
        if (valueStart == -1) {
            return "";
        }

        int valueEnd = json.indexOf('"', valueStart + 1);
        if (valueEnd == -1) {
            return "";
        }

        return json.substring(valueStart + 1, valueEnd).replace("\\\"", "\"");
    }
}
