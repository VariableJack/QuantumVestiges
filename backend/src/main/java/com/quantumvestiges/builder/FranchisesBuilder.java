package com.quantumvestiges.builder;

import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;

import lombok.NonNull;
import java.util.List;
import java.util.Objects;

import com.quantumvestiges.builder.converter.FranchisesBuilderConverter;
import com.quantumvestiges.component.dto.FranchiseComponentDTO;
import com.quantumvestiges.dao.FranchisesDAO;
import com.quantumvestiges.dao.dto.FranchiseDAODTO;

@Component
public class FranchisesBuilder {
    @Autowired
    private FranchisesBuilderConverter franchisesBuilderConverter;
    @Autowired
    private FranchisesDAO franchisesDAO;

    public List<FranchiseComponentDTO> getFranchises() {
        return franchisesDAO.getFranchises()
            .stream()
            .map((franchise) -> franchisesBuilderConverter.convertFranchiseDAODTOToComponentDTO(franchise))
            .toList();
    }

    public FranchiseComponentDTO getFranchiseByFilters(@NonNull FranchiseComponentDTO franchiseFilters) {
        final FranchiseDAODTO output = franchisesDAO.getFranchiseByFilters(franchisesBuilderConverter
            .convertFranchiseComponentDTOToDAODTO(franchiseFilters));
        if (Objects.isNull(output)) {
            return null;
        }
        return franchisesBuilderConverter.convertFranchiseDAODTOToComponentDTO(output);
    }
    
    public FranchiseComponentDTO insertFranchise(@NonNull FranchiseComponentDTO franchise) {
        final FranchiseDAODTO output = franchisesDAO.insertFranchise(franchisesBuilderConverter
            .convertFranchiseComponentDTOToDAODTO(franchise));
        return franchisesBuilderConverter.convertFranchiseDAODTOToComponentDTO(output);
    }

    public void updateFranchise(@NonNull FranchiseComponentDTO franchise) {
        franchisesDAO.updateFranchise(franchisesBuilderConverter.convertFranchiseComponentDTOToDAODTO(franchise));
    }
}
