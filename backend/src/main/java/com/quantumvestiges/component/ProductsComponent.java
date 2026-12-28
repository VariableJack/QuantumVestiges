package com.quantumvestiges.component;

import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import lombok.NonNull;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import com.quantumvestiges.builder.ProductsBuilder;
import com.quantumvestiges.builder.FranchisesBuilder;
import com.quantumvestiges.component.UtilityAPIsComponent;
import com.quantumvestiges.component.dto.ProductComponentDTO;
import com.quantumvestiges.component.dto.FranchiseComponentDTO;
import com.quantumvestiges.component.dto.GetFileNamesForGameOutputComponentDTO;
import com.quantumvestiges.component.dto.GetInstallerOutputComponentDTO;
import com.quantumvestiges.component.dto.GeneratePresignedUrlsComponentDTO;
import com.quantumvestiges.component.dto.GeneratePresignedUrlsOutputComponentDTO;
import com.quantumvestiges.shared.Constants;
import com.quantumvestiges.shared.Utility;

@Component
public class ProductsComponent {
    @Autowired
    private UtilityAPIsComponent utilityAPIsComponent;
    @Autowired
    private ProductsBuilder productsBuilder;
    @Autowired
    private FranchisesBuilder franchisesBuilder;
    @Value("${s3.bucket.name.games}")
    private String gameS3BucketName;
    private static final Logger logger = LogManager.getLogger(ProductsComponent.class);

    public List<ProductComponentDTO> getProducts(@NonNull Long franchiseId) {
        final List<ProductComponentDTO> products = productsBuilder.getProducts(franchiseId);
        final List<String> fileNames = new ArrayList<>();
        products.stream().forEach((product) -> {
            fileNames.add(product.getThumbnail());
        });
        final GeneratePresignedUrlsComponentDTO generatePresignedUrlsInput = GeneratePresignedUrlsComponentDTO
            .builder()
            .fileNames(fileNames)
            .method("GET")
            .bucketName(gameS3BucketName)
            .build();
        final GeneratePresignedUrlsOutputComponentDTO generatePresignedUrlsOutput = utilityAPIsComponent.generatePresignedUrls(generatePresignedUrlsInput);
        products.stream().forEach((product) -> {
            product.setThumbnail(generatePresignedUrlsOutput.getPresignedUrls().get(product.getThumbnail()));
        });
        return products;
    }

    public ProductComponentDTO getProductById(@NonNull Long productId) {
        final ProductComponentDTO output = productsBuilder.getProductByFilters(ProductComponentDTO.builder().productId(productId).build());
        if (Objects.isNull(output)) {
            logger.warn("Product {} does not exist", productId);
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("Product at id %s does not exist", productId));
        }
        final List<String> fileNames = new ArrayList<>();
        final List<String> assets = Arrays.asList(output.getAssets().split(","));
        fileNames.addAll(assets);
        fileNames.add(output.getThumbnail());
        final GeneratePresignedUrlsComponentDTO generatePresignedUrlsInput = GeneratePresignedUrlsComponentDTO
            .builder()
            .fileNames(fileNames)
            .method("GET")
            .bucketName(gameS3BucketName)
            .build();
        final GeneratePresignedUrlsOutputComponentDTO generatePresignedUrlsOutput = utilityAPIsComponent.generatePresignedUrls(generatePresignedUrlsInput);
        final List<String> assetsUrls = assets.stream().map((asset) -> generatePresignedUrlsOutput.getPresignedUrls().get(asset)).toList();
        output.setThumbnail(generatePresignedUrlsOutput.getPresignedUrls().get(output.getThumbnail()));
        output.setAssets(String.join(",", assetsUrls));
        return output;
    }

    public ProductComponentDTO uploadProduct(@NonNull ProductComponentDTO input, @NonNull String username, @NonNull List<String> groups) {
        final ProductComponentDTO product = productsBuilder.getProductByFilters(input);
        if (!Utility.listContainSharedElement(groups, Constants.DEVELOPMENT_TEAM)) {
            logger.warn("User {} cannot create a franchise", username);
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "You are not permitted to create a franchise");
        }
        if (Objects.nonNull(product)) {
            final String productName = product.getProductName();
            logger.warn("Product {} already exists", productName);
            throw new ResponseStatusException(HttpStatus.CONFLICT, String.format("Product with name %s already exists", productName));
        }
        final Long franchiseId = input.getFranchiseId();
        final FranchiseComponentDTO franchise = franchisesBuilder.getFranchiseByFilters(FranchiseComponentDTO.builder().franchiseId(franchiseId).build());
        if (Objects.isNull(franchise)) {
            logger.warn("Franchise {} does not exist", franchiseId);
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("Franchise at id %s does not exist", franchiseId));
        }
        return productsBuilder.insertProduct(input, franchise.getFranchiseName());
    }

    public GetFileNamesForGameOutputComponentDTO getFileNamesForProduct(@NonNull Long productId) {
        final ProductComponentDTO filter = ProductComponentDTO
            .builder()
            .productId(productId)
            .build();
        final ProductComponentDTO product = productsBuilder.getProductByFilters(filter);
        if (Objects.isNull(product)) {
            logger.warn("Product {} does not exist", productId);
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("Product at id %s does not exist", productId));
        }
        return productsBuilder.getFileNamesForProduct(product.getProductName());
    }

    public GetInstallerOutputComponentDTO getInstaller() {
        return productsBuilder.getInstaller();
    }

    public List<ProductComponentDTO> getProductsByOwner(@NonNull String username) {
        final List<ProductComponentDTO> products = productsBuilder.getProductsByOwner(username);
        final List<String> fileNames = new ArrayList<>();
        products.stream().forEach((product) -> {
            fileNames.add(product.getThumbnail());
        });
        final GeneratePresignedUrlsComponentDTO generatePresignedUrlsInput = GeneratePresignedUrlsComponentDTO
            .builder()
            .fileNames(fileNames)
            .method("GET")
            .bucketName(gameS3BucketName)
            .build();
        final GeneratePresignedUrlsOutputComponentDTO generatePresignedUrlsOutput = utilityAPIsComponent.generatePresignedUrls(generatePresignedUrlsInput);
        products.stream().forEach((product) -> {
            product.setThumbnail(generatePresignedUrlsOutput.getPresignedUrls().get(product.getThumbnail()));
        });
        return products;
    }

    public void updateProduct(@NonNull ProductComponentDTO input, @NonNull String username) {
        // TODO - allow asset files to be added or removed, and the thumbnail file to be changed
        final ProductComponentDTO product = productsBuilder.getProductByFilters(input);
        final String productName = input.getProductName();
        if (Objects.isNull(product)) {
            logger.warn("Product {} does not exist", productName);
            throw new ResponseStatusException(HttpStatus.CONFLICT, String.format("Product with name %s does not exist", productName));
        }
        if (!product.getOwner().equals(username)) {
            logger.warn("User {} cannot update a product not associated with them", username);
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "You are not permitted to update a product not your own");
        }
        boolean shouldUpdate = false;
        if (Objects.nonNull(input.getDescription()) && !input.getDescription().equals(product.getDescription())) {
            product.setDescription(input.getDescription());
            shouldUpdate = true;
        } else {
            product.setDescription(null);
        }
        if (Objects.nonNull(input.getPrice()) && !input.getPrice().equals(product.getPrice())) {
            product.setPrice(input.getPrice());
            shouldUpdate = true;
        } else {
            product.setPrice(null);
        }
        if (Objects.nonNull(input.getReleaseDate())) {
            if (product.getReleaseState().equals(Constants.RELEASE)) {
                logger.warn("A product that has already been release cannot have the release date set");
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "A product that has already been release cannot have the release date set");
            }
            if (Objects.nonNull(input.getReleaseState()) && input.getReleaseState().equals(Constants.RELEASE)) {
                logger.warn("A product that has been marked for immediate release cannot have the release date set");
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "A product that has been marked for immediate release cannot have the release date set");
            }
            product.setReleaseDate(input.getReleaseDate());
            shouldUpdate = true;
        } else {
            product.setReleaseDate(null);
        }
        if (Objects.nonNull(input.getReleaseState()) && !input.getReleaseState().equals(product.getReleaseState())) {
            if (input.getReleaseState().equals(Constants.DEVELOPMENT)) {
                logger.warn("A product cannot be un-released");
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "A product cannot be un-released");
            }
            product.setReleaseState(input.getReleaseState());
            shouldUpdate = true;
        } else {
            product.setReleaseState(null);
        }
        if (shouldUpdate) {
            productsBuilder.updateProduct(product);
        }
    }
}