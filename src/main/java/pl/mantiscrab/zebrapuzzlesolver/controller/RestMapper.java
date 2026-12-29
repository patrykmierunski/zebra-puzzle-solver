package pl.mantiscrab.zebrapuzzlesolver.controller;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import pl.mantiscrab.zebrapuzzlesolver.rest.model.*;
import pl.mantiscrab.zebrapuzzlesolver.dto.*;


import java.util.List;

@Mapper ( imports = pl.mantiscrab.zebrapuzzlesolver.rest.model.ConstraintType.class)
abstract class RestMapper {
    abstract List<DimensionDto> mapDimensions(List<Dimension> dimensions);

    @Mapping(target = "dimensionName", source = "name")
    @Mapping(target = "attributeNames", source = "attributes")
    abstract DimensionDto map(Dimension dimension);

    abstract List<ConstraintDto> mapConstraints(List<Constraint> constraints);

    @Mapping(target = "isConstraint",
            expression = "java(constraint.getConstraintType() == ConstraintType.IS)")
    abstract ConstraintDto mapConstraint(Constraint constraint);

    abstract CoordinateDto mapCoordinate(Coordinate constraint);

    DimensionNameDto mapDimensionName(String value) {
        return new DimensionNameDto(value);
    }

    AttributeNameDto mapAttributeName(String string) {
        return new AttributeNameDto(string);
    }

    abstract List<SolutionGroup> mapSolutionGroups(List<SolutionDto> solutions);

    String map(AttributeNameDto attributeNameDto) {
        return attributeNameDto.getAttributeName();
    }

    String map(DimensionNameDto value) {
        return value.dimensionName();
    }
}
