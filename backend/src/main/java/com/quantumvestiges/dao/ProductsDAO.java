package com.quantumvestiges.dao;

import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import lombok.NonNull;

import java.util.Date;
import java.util.List;
import java.util.Objects;

import com.quantumvestiges.dao.mapper.ProductsDAOMapper;
import com.quantumvestiges.dao.dto.ProductDAODTO;
import com.quantumvestiges.shared.Utility;

@Component
public class ProductsDAO {
    @Autowired
    private ProductsDAOMapper mapper;
    private static final Logger logger = LogManager.getLogger(ProductsDAO.class);

    public List<ProductDAODTO> getProducts(@NonNull Long franchiseId) {
        final Date startDate = new Date();
        logger.info("Fetching products by franchiseId {}", franchiseId);
        try {
            return mapper.getProducts(franchiseId);
        } catch (Exception e) {
            logger.error("getProducts failed due to ", e);
            throw e;
        } finally {
            logger.info("Finished running SQL query in {} ms", Utility.getElapsedTime(startDate));
        }
    }

    public ProductDAODTO getProductByFilters(@NonNull ProductDAODTO productFilters) {
        final Date startDate = new Date();
        logger.info("Fetching game by productFilters {}", productFilters);
        try {
            return mapper.getProductByFilters(productFilters);
        } catch (Exception e) {
            logger.error("getProductByFilters failed due to ", e);
            throw e;
        } finally {
            logger.info("Finished running SQL query in {} ms", Utility.getElapsedTime(startDate));
        }
    }

    public ProductDAODTO insertProduct(@NonNull ProductDAODTO product) {
        final Date startDate = new Date();
        logger.info("Inserting product {}", product);
        try {
            mapper.insertProduct(product);
            return mapper.getProductByFilters(product);
        } catch (Exception e) {
            logger.error("insertProduct failed due to ", e);
            throw e;
        } finally {
            logger.info("Finished running SQL query in {} ms", Utility.getElapsedTime(startDate));
        }
    }

    public List<ProductDAODTO> getProductsByOwner(@NonNull String username) {
        final Date startDate = new Date();
        logger.info("Fetching products by username {}", username);
        try {
            return mapper.getProductsByOwner(username);
        } catch (Exception e) {
            logger.error("getProductsByOwner failed due to ", e);
            throw e;
        } finally {
            logger.info("Finished running SQL query in {} ms", Utility.getElapsedTime(startDate));
        }
    }

    public void updateProduct(@NonNull ProductDAODTO product) {
        final Date startDate = new Date();
        logger.info("Updating product {}", product);
        try {
            mapper.updateProduct(product);
        } catch (Exception e) {
            logger.error("updateProduct failed due to ", e);
            throw e;
        } finally {
            logger.info("Finished running SQL query in {} ms", Utility.getElapsedTime(startDate));
        }
    }

    public void setOrUpdateReleaseSchedule(@NonNull ProductDAODTO input) {
        final Date startDate = new Date();
        logger.info("Setting release schedule {}", input);
        try {
            mapper.setOrUpdateReleaseSchedule(input);
        } catch (Exception e) {
            logger.error("setReleaseSchedule failed due to ", e);
            throw e;
        } finally {
            logger.info("Finished running SQL query in {} ms", Utility.getElapsedTime(startDate));
        }
    }
}
