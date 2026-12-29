package com.quantumvestiges.shared;

import java.util.ArrayList;
import java.util.List;
import java.sql.Timestamp;

import com.quantumvestiges.activity.dto.*;
import com.quantumvestiges.component.dto.*;
import com.quantumvestiges.dao.dto.*;

public class TestConstants {
    private TestConstants() {}
    /* Miscellaneous constants */
    public static final Timestamp TIMESTAMP_1 = new Timestamp(1767225600000L); // January 1, 2026
    public static final Timestamp TIMESTAMP_2 = new Timestamp(1767830400000L); // January 8, 2026
    /* Users */
    public static final String USER_1 = "User 1";
    public static final String USER_2 = "User 2";
    public static final String ADMINISTRATOR_1 = "Admin 1";
    public static final String ADMINISTRATOR_2 = "Admin 2";
    public static final String MODERATOR_1 = "Moderator 1";
    public static final String MODERATOR_2 = "Moderator 2";
    public static final String GAME_DEVELOPER_1 = "Game Developer 1";
    public static final String GAME_DEVELOPER_2 = "Game Developer 2";
    /* Franchises */
    public static final String FRANCHISE_NAME_1 = "Franchise 1";
    public static final String FRANCHISE_NAME_2 = "Franchise 2";
    public static final String FRANCHISE_NAME_3 = "Franchise 3";
    public static final String FRANCHISE_DESCRIPTION_1 = "Franchise Description 1";
    public static final String FRANCHISE_DESCRIPTION_2 = "Franchise Description 2";
    public static final String FRANCHISE_DESCRIPTION_3 = "Franchise Description 3";
    public static final List<FranchiseActivityDTO> FRANCHISES_ACTIVITY_DTO = List.of(
        FranchiseActivityDTO
            .builder()
            .franchiseId(1L)
            .franchiseName(FRANCHISE_NAME_1)
            .description(FRANCHISE_DESCRIPTION_1)
            .createTime(TIMESTAMP_1)
            .owner(ADMINISTRATOR_1)
            .lastUpdateTime(TIMESTAMP_2)
            .build(),
        FranchiseActivityDTO
            .builder()
            .franchiseId(2L)
            .franchiseName(FRANCHISE_NAME_2)
            .description(FRANCHISE_DESCRIPTION_2)
            .createTime(TIMESTAMP_1)
            .owner(ADMINISTRATOR_1)
            .lastUpdateTime(TIMESTAMP_2)
            .build(),
        FranchiseActivityDTO
            .builder()
            .franchiseId(3L)
            .franchiseName(FRANCHISE_NAME_3)
            .description(FRANCHISE_DESCRIPTION_3)
            .createTime(TIMESTAMP_1)
            .owner(ADMINISTRATOR_1)
            .lastUpdateTime(TIMESTAMP_2)
            .build());
    public static final List<FranchiseComponentDTO> FRANCHISES_COMPONENT_DTO = List.of(
        FranchiseComponentDTO
            .builder()
            .franchiseId(1L)
            .franchiseName(FRANCHISE_NAME_1)
            .description(FRANCHISE_DESCRIPTION_1)
            .createTime(TIMESTAMP_1)
            .owner(ADMINISTRATOR_1)
            .lastUpdateTime(TIMESTAMP_2)
            .build(),
        FranchiseComponentDTO
            .builder()
            .franchiseId(2L)
            .franchiseName(FRANCHISE_NAME_2)
            .description(FRANCHISE_DESCRIPTION_2)
            .createTime(TIMESTAMP_1)
            .owner(ADMINISTRATOR_1)
            .lastUpdateTime(TIMESTAMP_2)
            .build(),
        FranchiseComponentDTO
            .builder()
            .franchiseId(3L)
            .franchiseName(FRANCHISE_NAME_3)
            .description(FRANCHISE_DESCRIPTION_3)
            .createTime(TIMESTAMP_1)
            .owner(ADMINISTRATOR_1)
            .lastUpdateTime(TIMESTAMP_2)
            .build());
    public static final List<FranchiseDAODTO> FRANCHISES_DAO_DTO = List.of(
        FranchiseDAODTO
            .builder()
            .franchiseId(1L)
            .franchiseName(FRANCHISE_NAME_1)
            .description(FRANCHISE_DESCRIPTION_1)
            .createTime(TIMESTAMP_1)
            .owner(ADMINISTRATOR_1)
            .lastUpdateTime(TIMESTAMP_2)
            .build(),
        FranchiseDAODTO
            .builder()
            .franchiseId(2L)
            .franchiseName(FRANCHISE_NAME_2)
            .description(FRANCHISE_DESCRIPTION_2)
            .createTime(TIMESTAMP_1)
            .owner(ADMINISTRATOR_1)
            .lastUpdateTime(TIMESTAMP_2)
            .build(),
        FranchiseDAODTO
            .builder()
            .franchiseId(3L)
            .franchiseName(FRANCHISE_NAME_3)
            .description(FRANCHISE_DESCRIPTION_3)
            .createTime(TIMESTAMP_1)
            .owner(ADMINISTRATOR_1)
            .lastUpdateTime(TIMESTAMP_2)
            .build());
    /* Products */
    public static final String THUMBNAIL = "presigned_url.png";
    public static final String ASSETS = "video.mp4,video2.mp4,image1.png,image2.jpeg";
    public static final List<ProductActivityDTO> generateListOfProductActivityDTO(final long countGames, final long countDLCs) {
        final List<ProductActivityDTO> products = new ArrayList<>();
        for (long index = 0; index < countGames; index++) {
            products.add(ProductActivityDTO.builder()
                .productId(index + 1)
                .productName(String.format("Product %s", index + 1))
                .parentProductId(null)
                .productType("GAME")
                .franchiseId(index % 3 + 1)
                .franchiseName(FRANCHISES_DAO_DTO.get((int) index % 3).getFranchiseName())
                .description(String.format("Product %s", index + 1))
                .thumbnail(THUMBNAIL)
                .assets(ASSETS)
                .releaseDate(TIMESTAMP_1)
                .owner(ADMINISTRATOR_1)
                .releaseState(Constants.RELEASE)
                .price(0)
                .build());
        }
        for (long index = countGames; index < countDLCs + countGames; index++) {
            products.add(ProductActivityDTO.builder()
                .productId(index + 1 + countGames)
                .productName(String.format("Product %s", index + 1))
                .parentProductId(index % countGames + 1)
                .productType("DLC")
                .franchiseId(index % 3 + 1)
                .franchiseName(FRANCHISES_DAO_DTO.get((int) index % 3).getFranchiseName())
                .description(String.format("Product %s", index + 1))
                .thumbnail(THUMBNAIL)
                .assets(ASSETS)
                .releaseDate(TIMESTAMP_1)
                .owner(ADMINISTRATOR_1)
                .releaseState(Constants.RELEASE)
                .price(0)
                .build());
        }
        return products;
    }
    public static final List<ProductComponentDTO> generateListOfProductComponentDTO(final long countGames, final long countDLCs) {
        final List<ProductComponentDTO> products = new ArrayList<>();
        for (long index = 0; index < countGames; index++) {
            products.add(ProductComponentDTO.builder()
                .productId(index + 1)
                .productName(String.format("Product %s", index + 1))
                .parentProductId(null)
                .productType("GAME")
                .franchiseId(index % 3 + 1)
                .franchiseName(FRANCHISES_DAO_DTO.get((int) index % 3).getFranchiseName())
                .description(String.format("Product %s", index + 1))
                .thumbnail(THUMBNAIL)
                .assets(ASSETS)
                .releaseDate(TIMESTAMP_1)
                .owner(ADMINISTRATOR_1)
                .releaseState(Constants.RELEASE)
                .price(0)
                .build());
        }
        for (long index = countGames; index < countDLCs + countGames; index++) {
            products.add(ProductComponentDTO.builder()
                .productId(index + 1 + countGames)
                .productName(String.format("Product %s", index + 1))
                .parentProductId(index % countGames + 1)
                .productType("DLC")
                .franchiseId(index % 3 + 1)
                .franchiseName(FRANCHISES_DAO_DTO.get((int) index % 3).getFranchiseName())
                .description(String.format("Product %s", index + 1))
                .thumbnail(THUMBNAIL)
                .assets(ASSETS)
                .releaseDate(TIMESTAMP_1)
                .owner(ADMINISTRATOR_1)
                .releaseState(Constants.RELEASE)
                .price(0)
                .build());
        }
        return products;
    }
    public static final List<ProductDAODTO> generateListOfProductDAODTO(final long countGames, final long countDLCs) {
        final List<ProductDAODTO> products = new ArrayList<>();
        for (long index = 0; index < countGames; index++) {
            products.add(ProductDAODTO.builder()
                .productId(index + 1)
                .productName(String.format("Product %s", index + 1))
                .parentProductId(null)
                .productType("GAME")
                .franchiseId(index % 3 + 1)
                .franchiseName(FRANCHISES_DAO_DTO.get((int) index % 3).getFranchiseName())
                .description(String.format("Product %s", index + 1))
                .thumbnail(THUMBNAIL)
                .assets(ASSETS)
                .releaseDate(TIMESTAMP_1)
                .owner(ADMINISTRATOR_1)
                .releaseState(Constants.RELEASE)
                .price(0)
                .build());
        }
        for (long index = countGames; index < countDLCs + countGames; index++) {
            products.add(ProductDAODTO.builder()
                .productId(index + 1)
                .productName(String.format("Product %s", index + 1))
                .parentProductId(index % countGames + 1)
                .productType("DLC")
                .franchiseId(index % 3 + 1)
                .franchiseName(FRANCHISES_DAO_DTO.get((int) index % 3).getFranchiseName())
                .description(String.format("Product %s", index + 1))
                .thumbnail(THUMBNAIL)
                .assets(ASSETS)
                .releaseDate(TIMESTAMP_1)
                .owner(ADMINISTRATOR_1)
                .releaseState(Constants.RELEASE)
                .price(0)
                .build());
        }
        return products;
    }
    /* Orders and Order Items*/
    public static final List<OrderItemActivityDTO> EXISTING_ORDER_ACTIVITY_LIST = List.of(
        OrderItemActivityDTO.builder()
            .orderItemId(1L)
            .orderId(1L)
            .productId(1L)
            .productName("Product 1")
            .franchiseName(FRANCHISE_NAME_1)
            .purchasePrice(0)
            .quantity(1)
            .build()
    );
    public static final List<OrderItemComponentDTO> EXISTING_ORDER_COMPONENT_LIST = List.of(
        OrderItemComponentDTO.builder()
            .orderItemId(1L)
            .orderId(1L)
            .productId(1L)
            .productName("Product 1")
            .franchiseName(FRANCHISE_NAME_1)
            .purchasePrice(0)
            .quantity(1)
            .build()
    );
    public static final List<OrderItemDAODTO> EXISTING_ORDER_DAO_LIST = List.of(
        OrderItemDAODTO.builder()
            .orderItemId(1L)
            .orderId(1L)
            .productId(1L)
            .productName("Product 1")
            .franchiseName(FRANCHISE_NAME_1)
            .purchasePrice(0)
            .quantity(1)
            .build()
    );
    public static final OrderActivityDTO ORDER_ACTIVITY_DTO = OrderActivityDTO.builder()
        .orderId(1L)
        .username(TestConstants.USER_1)
        .orderStatus("COMPLETED")
        .totalPurchasePrice(0)
        .createTime(TIMESTAMP_1)
        .checkoutTime(TIMESTAMP_2)
        .items(EXISTING_ORDER_ACTIVITY_LIST)
        .build();
    public static final OrderComponentDTO ORDER_COMPONENT_DTO = OrderComponentDTO.builder()
        .orderId(1L)
        .username(TestConstants.USER_1)
        .orderStatus("COMPLETED")
        .totalPurchasePrice(0)
        .createTime(TIMESTAMP_1)
        .checkoutTime(TIMESTAMP_2)
        .items(EXISTING_ORDER_COMPONENT_LIST)
        .build();
    public static final OrderDAODTO ORDER_DAO_DTO = OrderDAODTO.builder()
        .orderId(1L)
        .username(TestConstants.USER_1)
        .orderStatus("COMPLETED")
        .totalPurchasePrice(0)
        .createTime(TIMESTAMP_1)
        .checkoutTime(TIMESTAMP_2)
        .items(EXISTING_ORDER_DAO_LIST)
        .build();
    public static final List<PurchasedItemActivityDTO> generateListOfPurchasedItemActivityDTO(String username, final long countGames, final long countDLCs) {
        final List<PurchasedItemActivityDTO> purchsedItems = new ArrayList<>();
        for (long index = 0; index < countGames; index++) {
            purchsedItems.add(PurchasedItemActivityDTO
                .builder()
                .username(username)
                .productId(index + 1)
                .productName(String.format("Product %s", index + 1))
                .productType("GAME")
                .franchiseId(index % 3 + 1)
                .franchiseName(FRANCHISES_DAO_DTO.get((int) index % 3).getFranchiseName())
                .build());
        }
        for (long index = countGames; index < countDLCs + countGames; index++) {
            purchsedItems.add(PurchasedItemActivityDTO
                .builder()
                .username(username)
                .productId(index + 1)
                .productName(String.format("Product %s", index + 1))
                .productType("DLC")
                .franchiseId(index % 3 + 1)
                .franchiseName(FRANCHISES_DAO_DTO.get((int) index % 3).getFranchiseName())
                .build());
        }
        return purchsedItems;
    }
    public static final List<PurchasedItemComponentDTO> generateListOfPurchasedItemComponentDTO(String username, final long countGames, final long countDLCs) {
        final List<PurchasedItemComponentDTO> purchsedItems = new ArrayList<>();
        for (long index = 0; index < countGames; index++) {
            purchsedItems.add(PurchasedItemComponentDTO
                .builder()
                .username(username)
                .productId(index + 1)
                .productName(String.format("Product %s", index + 1))
                .productType("GAME")
                .franchiseId(index % 3 + 1)
                .franchiseName(FRANCHISES_DAO_DTO.get((int) index % 3).getFranchiseName())
                .build());
        }
        for (long index = countGames; index < countDLCs + countGames; index++) {
            purchsedItems.add(PurchasedItemComponentDTO
                .builder()
                .username(username)
                .productId(index + 1)
                .productName(String.format("Product %s", index + 1))
                .productType("DLC")
                .franchiseId(index % 3 + 1)
                .franchiseName(FRANCHISES_DAO_DTO.get((int) index % 3).getFranchiseName())
                .build());
        }
        return purchsedItems;
    }
    public static final List<PurchasedItemDAODTO> generateListOfPurchasedItemDAODTO(String username, final long countGames, final long countDLCs) {
        final List<PurchasedItemDAODTO> purchsedItems = new ArrayList<>();
        for (long index = 0; index < countGames; index++) {
            purchsedItems.add(PurchasedItemDAODTO
                .builder()
                .username(username)
                .productId(index + 1)
                .productName(String.format("Product %s", index + 1))
                .productType("GAME")
                .franchiseId(index % 3 + 1)
                .franchiseName(FRANCHISES_DAO_DTO.get((int) index % 3).getFranchiseName())
                .build());
        }
        for (long index = countGames; index < countDLCs + countGames; index++) {
            purchsedItems.add(PurchasedItemDAODTO
                .builder()
                .username(username)
                .productId(index + 1)
                .productName(String.format("Product %s", index + 1))
                .productType("DLC")
                .franchiseId(index % 3 + 1)
                .franchiseName(FRANCHISES_DAO_DTO.get((int) index % 3).getFranchiseName())
                .build());
        }
        return purchsedItems;
    }
}