package com.quantumvestiges.builder;

import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;

import lombok.NonNull;
import java.util.List;
import java.util.Objects;

import com.quantumvestiges.accessor.S3Accessor;
import com.quantumvestiges.builder.converter.ProductsBuilderConverter;
import com.quantumvestiges.component.dto.ProductComponentDTO;
import com.quantumvestiges.component.dto.GetFileNamesForGameOutputComponentDTO;
import com.quantumvestiges.component.dto.GetInstallerOutputComponentDTO;
import com.quantumvestiges.dao.ProductsDAO;
import com.quantumvestiges.dao.dto.ProductDAODTO;

import static com.quantumvestiges.shared.Constants.INSTALLER_FILE_NAME;

@Component
public class ProductsBuilder {
    @Autowired
    private ProductsBuilderConverter productsBuilderConverter;
    @Autowired
    private ProductsDAO productsDAO;
    @Autowired
    private S3Accessor s3Accessor;
    @Value("${s3.bucket.name.games}")
    private String gameS3BucketName;

    public List<ProductComponentDTO> getProducts(@NonNull Long franchiseId) {
        return productsDAO.getProducts(franchiseId)
            .stream()
            .map((product) -> productsBuilderConverter.convertProductDAODTOToComponentDTO(product))
            .toList();
    }

    public ProductComponentDTO getProductByFilters(@NonNull ProductComponentDTO productFilters) {
        final ProductDAODTO output = productsDAO.getProductByFilters(productsBuilderConverter
            .convertProductComponentDTOToDAODTO(productFilters, ""));
        if (Objects.isNull(output)) {
            return null;
        }
        return productsBuilderConverter.convertProductDAODTOToComponentDTO(output);
    }

    public ProductComponentDTO insertProduct(@NonNull ProductComponentDTO input, @NonNull String franchiseName) {
        final ProductDAODTO daoInput = productsBuilderConverter.convertProductComponentDTOToDAODTO(input, franchiseName);
        final ProductDAODTO daoOutput = productsDAO.insertProduct(daoInput);
        if (Objects.nonNull(daoOutput.getReleaseDate())) {
            productsDAO.setOrUpdateReleaseSchedule(daoOutput);
        }
        final ProductComponentDTO output = productsBuilderConverter.convertProductDAODTOToComponentDTO(daoOutput);
        return output;
    }

    public GetFileNamesForGameOutputComponentDTO getFileNamesForProduct(@NonNull String productName) {
        return GetFileNamesForGameOutputComponentDTO.builder().fileNames(s3Accessor.getFileNames(productName, gameS3BucketName)).build();
    }

    public GetInstallerOutputComponentDTO getInstaller() {
        return GetInstallerOutputComponentDTO.builder().installer(s3Accessor.generatePresignedUrl(INSTALLER_FILE_NAME, "GET", gameS3BucketName)).build();
    }

    public List<ProductComponentDTO> getProductsByOwner(@NonNull String username) {
        return productsDAO.getProductsByOwner(username)
            .stream()
            .map((product) -> productsBuilderConverter.convertProductDAODTOToComponentDTO(product))
            .toList();
    }

    public void updateProduct(@NonNull ProductComponentDTO input) {
        final ProductDAODTO daoInput = productsBuilderConverter.convertProductComponentDTOToDAODTO(input, "");
        productsDAO.updateProduct(daoInput);
        if (Objects.nonNull(daoInput.getReleaseDate())) {
            productsDAO.setOrUpdateReleaseSchedule(daoInput);
        }
    }
}