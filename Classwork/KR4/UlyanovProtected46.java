package ulyanov.access;

public class UlyanovProtected46 {
    protected String message() {
        return "Виклик protected";
    }

    public static String inPackage(UlyanovProtected46 object) {
        return object.message();
    }
}
