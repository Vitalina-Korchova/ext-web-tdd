package edu.korchova.testproject.response;

/*
    @author Віталіна
    @project test_prpject
    @class ApiResponse
    @version 1.0.0
    @since 22.03.2026 - 17-14
*/
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class ApiResponse<M extends BaseMetaData, D> {
    private M meta;
    private List<D> data;

    public ApiResponse(M meta, D data) {
        this.meta = meta;
        this.data = new ArrayList<>();
        this.data.add(data);
    }
    public ApiResponse(M meta) {
        this.meta = meta;
        this.data = new ArrayList<>();
    }


}