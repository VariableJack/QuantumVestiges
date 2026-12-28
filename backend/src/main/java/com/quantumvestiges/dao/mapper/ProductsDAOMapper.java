package com.quantumvestiges.dao.mapper;

import org.springframework.stereotype.Component;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import lombok.NonNull;
import java.util.List;

import com.quantumvestiges.dao.dto.ProductDAODTO;

@Component
@Mapper
public interface ProductsDAOMapper {
    public List<ProductDAODTO> getProducts(@Param("franchiseId") @NonNull Long franchiseId);
    public ProductDAODTO getProductByFilters(@Param("product") @NonNull ProductDAODTO productFilters);
    public void insertProduct(@Param("product") @NonNull ProductDAODTO product);
    public List<ProductDAODTO> getProductsByOwner(@Param("username") @NonNull String username);
    public void updateProduct(@Param("product") @NonNull ProductDAODTO product);
    public void setOrUpdateReleaseSchedule(@Param("product") @NonNull ProductDAODTO product);
}
