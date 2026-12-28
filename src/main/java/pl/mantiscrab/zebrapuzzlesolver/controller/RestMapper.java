package pl.mantiscrab.zebrapuzzlesolver.controller;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.openapitools.model.*;
import pl.mantiscrab.zebrapuzzlesolver.dto.*;

import java.util.List;

@Mapper
abstract class RestMapper {
    abstract List<DimensionDto> mapDimensions(List<Dimension> dimensions);

    @Mapping(target = "dimensionName", source = "name")
    @Mapping(target = "attributeNames", source = "attributes")
    abstract DimensionDto map(Dimension dimension);

    abstract List<ConstraintDto> mapConstraints(List<Constraint> constraints);

    abstract ConstraintDto mapConstraint(Constraint constraint);

    @Mapping(target = "firstAttribute", source = "firstAttribute")
    @Mapping(target = "secondAttribute", source = "secondAttribute")
    abstract CoordinateDto mapCoordinate(Coordinate constraint);

    DimensionNameDto mapDimensionName(String value) {
        return new DimensionNameDto(value);
    }

    AttributeNameDto mapAttributeName(String string) {
        return new AttributeNameDto(string);
    }

    Solution mapSolutiaon(List<SolutionDto> solutions) {
        return null;
    }

    abstract List<Solution> mapSolutions(List<SolutionDto> solutions);

    abstract Solution mapSolution(SolutionDto solutions);

    String map(AttributeNameDto attributeNameDto) {
        return attributeNameDto.getAttributeName();
    }

    String map(DimensionNameDto value) {
        return value.dimensionName();
    }
}
