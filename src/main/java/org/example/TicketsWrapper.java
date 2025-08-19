package org.example;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import lombok.Getter;
import lombok.Setter;
import lombok.SneakyThrows;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class TicketsWrapper {
    private List<Flight> tickets;
    private ObjectMapper objectMapper;

    public TicketsWrapper() {
        tickets = new ArrayList<>();
        objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
        objectMapper.configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false);
    }

    @SneakyThrows
    public List<Flight> getTickets(File file){
        JsonNode rootNode = objectMapper.readTree(file);
        JsonNode ticketsNode = rootNode.get("tickets");
        tickets = objectMapper.treeToValue(ticketsNode, new TypeReference<>() {});
        return tickets;
    }
}
