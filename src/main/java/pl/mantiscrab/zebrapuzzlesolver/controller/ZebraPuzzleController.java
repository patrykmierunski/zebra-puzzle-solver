package pl.mantiscrab.zebrapuzzlesolver.controller;

import lombok.AllArgsConstructor;
import org.mapstruct.factory.Mappers;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import pl.mantiscrab.zebrapuzzlesolver.ZebraPuzzleSolverFacade;
import pl.mantiscrab.zebrapuzzlesolver.dto.SolutionDto;
import org.openapitools.api.SolveApi;
import org.openapitools.model.SolutionGroup;
import org.openapitools.model.Puzzle;

import java.util.List;

@RestController
@AllArgsConstructor
class ZebraPuzzleController implements SolveApi {
    private final ZebraPuzzleSolverFacade facade;
    private final RestMapper restMapper = Mappers.getMapper(RestMapper.class);

    @Override
    public ResponseEntity<List<SolutionGroup>> solvePost(Puzzle puzzle) {
        List<SolutionDto> solutions = facade.solve(
                restMapper.mapDimensions(puzzle.getDimensions()),
                restMapper.mapConstraints(puzzle.getConstraints()));
        return ResponseEntity.ok(restMapper.mapSolutionGroups(solutions));
    }
}
