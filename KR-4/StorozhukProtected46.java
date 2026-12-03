package storozhuk.access;

public class StorozhukProtected46 {
    protected String message() {
        return "Доступ у пакеті";
    }

    public static String inPackage(StorozhukProtected46 object) {
        return object.message();
    }
}
