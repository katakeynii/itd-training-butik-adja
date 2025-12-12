package com.itd.boutiqueadja.service.mapper;

import com.itd.boutiqueadja.domain.Category;
import com.itd.boutiqueadja.service.dto.CategoryDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Category} and its DTO {@link CategoryDTO}.
 */
@Mapper(componentModel = "spring")
public interface CategoryMapper extends EntityMapper<CategoryDTO, Category> {}
