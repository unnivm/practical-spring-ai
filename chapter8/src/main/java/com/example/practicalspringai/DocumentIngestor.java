package com.example.practicalspringai;

import org.springframework.ai.document.Document;
import org.springframework.ai.reader.TextReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class DocumentIngestor {

    private final VectorStore vectorStore;

    public DocumentIngestor(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    @Bean
    ApplicationRunner ingest(@Value("classpath:docs/*.md") Resource[] docs) {
        return args -> {
            List<Document> documents = Arrays.stream(docs)
                    .map(TextReader::new)
                    .flatMap(reader -> reader.get().stream())
                    .toList();

            List<Document> chunks = TokenTextSplitter.builder()
                    .withChunkSize(400)
                    .build()
                    .split(documents);

            vectorStore.add(chunks);
            System.out.println("Ingested " + chunks.size() + " chunks");
        };
    }
}