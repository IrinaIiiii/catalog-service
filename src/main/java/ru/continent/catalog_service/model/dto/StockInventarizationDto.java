package ru.continent.catalog_service.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.util.Map;
import java.util.UUID;

@AllArgsConstructor
@Data
@Builder
public class StockInventarizationDto {

     private Map<String, Integer> map;

}
