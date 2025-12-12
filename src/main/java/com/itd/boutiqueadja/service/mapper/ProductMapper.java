package com.itd.boutiqueadja.service.mapper;

import com.itd.boutiqueadja.domain.Category;
import com.itd.boutiqueadja.domain.Product;
import com.itd.boutiqueadja.service.dto.CategoryDTO;
import com.itd.boutiqueadja.service.dto.ProductDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Product} and its DTO {@link ProductDTO}.
 */
@Mapper(componentModel = "spring")
public interface ProductMapper extends EntityMapper<ProductDTO, Product> {
    @Mapping(target = "category", source = "category", qualifiedByName = "categoryId")
    ProductDTO toDto(Product s);

    @Named("categoryId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    CategoryDTO toDtoCategoryId(Category category);
}
