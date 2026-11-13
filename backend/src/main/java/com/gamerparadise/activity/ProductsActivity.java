package com.gamerparadise.activity;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.apache.commons.lang3.StringUtils;

import lombok.NonNull;
import java.util.List;
import java.util.Objects;
import java.util.Map;

import com.gamerparadise.activity.converter.ProductsActivityConverter;
import com.gamerparadise.activity.dto.ProductActivityDTO;
import com.gamerparadise.activity.dto.GetFileNamesForGameOutputActivityDTO;
import com.gamerparadise.activity.dto.GetInstallerOutputActivityDTO;
import com.gamerparadise.component.ProductsComponent;
import com.gamerparadise.component.dto.ProductComponentDTO;
import com.gamerparadise.component.dto.GetFileNamesForGameOutputComponentDTO;
import com.gamerparadise.component.dto.GetInstallerOutputComponentDTO;

import com.gamerparadise.controller.objects.PublicEndpoint;
import com.gamerparadise.shared.Constants;
@RestController
public class ProductsActivity {
    @Autowired
    private ProductsActivityConverter productsActivityConverter;
    @Autowired
    private ProductsComponent productsComponent;
    private static final Logger logger = LogManager.getLogger(ProductsActivity.class);

    @PublicEndpoint
    @GetMapping(name="GetProducts",path="/products")
    public List<ProductActivityDTO> getProducts(@RequestParam(name="franchiseId",required=true) Integer franchiseId) {
        logger.info("Beginning to process getProducts for franchise ID {}", franchiseId.toString());
        final List<ProductComponentDTO> getProductsComponentOutput = productsComponent.getProducts(franchiseId);
        final List<ProductActivityDTO> convertedOutput = getProductsComponentOutput
            .stream()
            .map((game) -> productsActivityConverter.convertProductComponentDTOToActivityDTO(game))
            .toList();
        logger.info("Finished fetching {} products(s)", convertedOutput.size());
        return convertedOutput;
    }

    @PublicEndpoint
    @GetMapping(name="GetProductById",path="/product")
    public ProductActivityDTO getProductById(@RequestParam(name="productId",required=true) Integer productId) {
        logger.info("Beginning to process getProductById for product ID {}", productId.toString());
        final ProductComponentDTO output = productsComponent.getProductById(productId);
        final ProductActivityDTO convertedOutput = productsActivityConverter.convertProductComponentDTOToActivityDTO(output);
        logger.info("Finished fetching product {}", convertedOutput);
        return convertedOutput;
    }

    @PostMapping(name="UploadProduct",path="/product/create")
    public ProductActivityDTO uploadProduct(@AuthenticationPrincipal Jwt jwt, @NonNull @RequestBody ProductActivityDTO input) {
        final String username = jwt.getClaimAsString("username");
        final String group = jwt.getClaimAsStringList("cognito:groups").stream().filter(item -> item.equals("admin")).findFirst().orElse("user");
        if (!group.equals("admin")) {
            logger.warn("User {} cannot create a new product", username);
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "You are not permitted to create a new product");
        }
        if (StringUtils.isAllBlank(input.getProductName())
            || StringUtils.isAllBlank(input.getProductType())
            || StringUtils.isAllBlank(input.getFranchiseName())
            || StringUtils.isAllBlank(input.getDescription())
            || StringUtils.isAllBlank(input.getThumbnail())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "One or more required inputs is/are empty: product name, product type, franchise name, description, thumbnail URI");
        }
        if (StringUtils.isAllBlank(input.getAssets())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Asset list must contain at least one asset");
        }
        logger.info("Beginning to process uploadProduct with input {} for user {} under group", input, username, group);
        final ProductComponentDTO convertedInput = productsActivityConverter.convertProductActivityDTOToComponentDTO(input);
        convertedInput.setOwner(username);
        final boolean shouldSetReleaseDate = convertedInput.getReleaseDate().getTime() == 0 && convertedInput.getReleaseState().equals(Constants.DEVELOPMENT);
        convertedInput.setReleaseDate(shouldSetReleaseDate ? null : convertedInput.getReleaseDate());
        final ProductComponentDTO output = productsComponent.uploadProduct(convertedInput);
        final ProductActivityDTO convertedOutput = productsActivityConverter.convertProductComponentDTOToActivityDTO(output);
        logger.info("Finished processing uploadProduct on {}", convertedOutput);
        return convertedOutput;
    }

    @PublicEndpoint
    @GetMapping(name="GetFileNamesForProduct",path="/products/files")
    public GetFileNamesForGameOutputActivityDTO getFileNamesForProduct(@RequestParam(name="productId",required=true) Integer productId) {
        logger.info("Beginning to process getFileNamesForProduct for productId {}", productId);
        final GetFileNamesForGameOutputComponentDTO output = productsComponent.getFileNamesForProduct(productId);
        final GetFileNamesForGameOutputActivityDTO convertedOutput = productsActivityConverter.convertGetFileNamesForGameOutputActivityDTOToComponentDTO(output);
        logger.info("Finished processing getFileNamesForProduct on {}", convertedOutput);
        return convertedOutput;
    }

    @PublicEndpoint
    @GetMapping(name="GetInstaller",path="/installer")
    public GetInstallerOutputActivityDTO getInstaller() {
        logger.info("Beginning to process getInstaller");
        final GetInstallerOutputComponentDTO output = productsComponent.getInstaller();
        final GetInstallerOutputActivityDTO convertedOutput = productsActivityConverter.convertGetInstallerOutputComponentDTOToActivityDTO(output);
        logger.info("Finished processing getInstaller on {}", convertedOutput);
        return convertedOutput;
    }

    @GetMapping(name="GetProductsAsOwner",path="/owner-products")
    public List<ProductActivityDTO> getProductsAsOwner(@AuthenticationPrincipal Jwt jwt) {
        final String username = jwt.getClaimAsString("username");
        logger.info("Beginning to process getProductsAsOwner for user {}", username);
        final List<ProductComponentDTO> getProductsComponentOutput = productsComponent.getProductsByOwner(username);
        final List<ProductActivityDTO> convertedOutput = getProductsComponentOutput
            .stream()
            .map((game) -> productsActivityConverter.convertProductComponentDTOToActivityDTO(game))
            .toList();
        logger.info("Finished fetching {} products(s)", convertedOutput.size());
        return convertedOutput;
    }

    @PostMapping(name="ReleaseProduct",path="/product/release")
    public void releaseProduct (@AuthenticationPrincipal Jwt jwt, @NonNull @RequestBody ProductActivityDTO input) {
        final String username = jwt.getClaimAsString("username");
        final String group = jwt.getClaimAsStringList("cognito:groups").stream().filter(item -> item.equals("admin")).findFirst().orElse("user");
        if (!group.equals("admin")) {
            logger.warn("User {} cannot release a product", username);
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "You are not permitted to release a product");
        }
        if (!input.getOwner().equals(username)) {
            logger.warn("User {} cannot release a product not associated with them", username);
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "You are not permitted to release a product not your own");
        }
        logger.info("Beginning to process releaseProduct with input {} for user {} under group", input, username, group);
        final ProductComponentDTO convertedInput = productsActivityConverter.convertProductActivityDTOToComponentDTO(input);
        convertedInput.setOwner(username);
        productsComponent.releaseProduct(convertedInput);
        logger.info("Finished releasing products");
    }
}