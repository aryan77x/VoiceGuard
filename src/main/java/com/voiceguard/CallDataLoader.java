
package com.voiceguard;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class CallDataLoader {

    private final ObjectMapper mapper = new ObjectMapper();

    public List<CallRecord> loadCalls(String filePath)
            throws IOException {

        File file = new File(filePath);

        if (!file.exists()) {
            throw new IOException(
                    "Input file not found: " + filePath
            );
        }

        return mapper.readValue(
                file,
                new TypeReference<List<CallRecord>>() {}
        );
    }
}
