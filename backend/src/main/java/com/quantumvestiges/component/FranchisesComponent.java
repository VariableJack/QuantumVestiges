package com.quantumvestiges.component;

import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import lombok.NonNull;
import java.util.List;
import java.util.Objects;

import com.quantumvestiges.builder.FranchisesBuilder;
import com.quantumvestiges.component.dto.FranchiseComponentDTO;
import com.quantumvestiges.shared.Constants;
import com.quantumvestiges.shared.Utility;

@Component
public class FranchisesComponent {
    @Autowired
    private FranchisesBuilder franchisesBuilder;
    private static final Logger logger = LogManager.getLogger(FranchisesComponent.class);

    public List<FranchiseComponentDTO> getFranchises() {
        return franchisesBuilder.getFranchises();
    }

    public FranchiseComponentDTO getFranchiseById(@NonNull Long franchiseId) {
        final FranchiseComponentDTO output = franchisesBuilder.getFranchiseByFilters(FranchiseComponentDTO.builder().franchiseId(franchiseId).build());
        if (Objects.isNull(output)) {
            logger.warn("Franchise {} does not exist", franchiseId);
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("Franchise at id %s does not exist", franchiseId));
        }
        return output;
    }

    public FranchiseComponentDTO insertFranchise(@NonNull FranchiseComponentDTO input, @NonNull String username, @NonNull List<String> groups) {
        final String franchiseName = input.getFranchiseName();
        final FranchiseComponentDTO output = franchisesBuilder.getFranchiseByFilters(input);
        if (!Utility.listContainSharedElement(groups, Constants.DEVELOPMENT_TEAM)) {
            logger.warn("User {} cannot create a franchise", username);
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "You are not permitted to create a franchise");
        }
        if (Objects.nonNull(output)) {
            logger.warn("Franchise {} already exists", franchiseName);
            throw new ResponseStatusException(HttpStatus.CONFLICT, String.format("Franchise with name %s already exists", franchiseName));
        }
        return franchisesBuilder.insertFranchise(input);
    }

    public void updateFranchise(@NonNull FranchiseComponentDTO input, @NonNull String username, @NonNull List<String> groups) {
        final FranchiseComponentDTO franchise = franchisesBuilder.getFranchiseByFilters(FranchiseComponentDTO.builder().franchiseId(input.getFranchiseId()).build());
        final String franchiseName = franchise.getFranchiseName();
        if (Objects.isNull(franchise)) {
            logger.warn("Franchise {} does not exist", franchiseName);
            throw new ResponseStatusException(HttpStatus.CONFLICT, String.format("Franchise with name %s does not exist", franchiseName));
        }
        if (!Utility.listContainSharedElement(groups, Constants.DEVELOPMENT_TEAM)) {
            logger.warn("User {} cannot update a franchise ", username);
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "You are not permitted to create a franchise");
        }
        if (!franchise.getOwner().equals(username)) {
            logger.warn("User {} cannot update a franchise not associated with them", username);
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "You are not permitted to update a franchise not your own");
        }
        boolean shouldUpdate = false;
        if (Objects.nonNull(input.getDescription()) && !input.getDescription().equals(franchise.getDescription())) {
            franchise.setDescription(input.getDescription());
            shouldUpdate = true;
        } else {
            franchise.setDescription(null);
        }
        if (shouldUpdate) {
            franchisesBuilder.updateFranchise(franchise);
        }
    }
}