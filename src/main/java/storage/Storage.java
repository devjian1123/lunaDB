package storage;

import java.util.List;

public interface Storage {

    void write(String table, String row);

    List<String> readAll(String table);
}
