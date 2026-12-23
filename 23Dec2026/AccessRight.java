public class AccessRight {
    public static void main(String[] args) {
        int code = 5;

        int view = 1;
        int edit = 2;
        int delete = 4;

        String v = (code & view) != 0 ? "Yes" : "No";
        String e = (code & edit) != 0 ? "Yes" : "No";
        String d = (code & delete) != 0 ? "Yes" : "No";

        System.out.println("Code " + code + " -> View: " + v
                + " | Edit: " + e + " | Delete: " + d);
    }
}