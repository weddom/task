package org.example;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;

public class FileCabinet implements Cabinet{

    private List<Folder> folders;

    FileCabinet(List<Folder> folders) {
        this.folders = Objects.requireNonNull(folders);
    }

    @Override
    public Optional<Folder> findFolderByName(String name) {
        return flatten(folders)
                .filter(f -> f.getName().equals(name))
                .findFirst();
    }

    @Override
    public List<Folder> findFoldersBySize(String size) {
        return flatten(folders)
                .filter(f -> f.getSize().equals(size))
                .toList();
    }

    @Override
    public int count() {
        return (int) flatten(folders).count();
    }

    private Stream<Folder> flatten(List<Folder> nodes) {
        return nodes.stream().flatMap(folder ->
                folder instanceof MultiFolder multi
                        ? Stream.concat(Stream.of(folder), flatten(multi.getFolders()))
                        : Stream.of(folder)
        );
    }
}
