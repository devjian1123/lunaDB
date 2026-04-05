import storage.FileStorage;
import storage.Storage;

void main() {
    Storage storage = new FileStorage("data");

    storage.write("users", "1,devjian1123");
    storage.write("users", "2,devjian2123");

    List<String> rows = storage.readAll("users");
    for (String row : rows) {
        System.out.println(row);
    }
}
