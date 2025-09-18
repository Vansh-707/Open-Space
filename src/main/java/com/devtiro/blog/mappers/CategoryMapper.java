package com.devtiro.blog.mappers;

import com.devtiro.blog.domain.PostStatus;
import com.devtiro.blog.domain.dtos.CategoryDto;
import com.devtiro.blog.domain.dtos.CreateCategoryRequest;
import com.devtiro.blog.domain.entities.Category;
import com.devtiro.blog.domain.entities.Post;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE) // unmappedTargetPolicy :- if we cannot map the properties to target then just ignore those and not throw exception . 
public interface CategoryMapper {

    @Mapping(target = "postCount", source="posts", qualifiedByName = "calculatePostCount") // since category enetity does not have postCount fature but dto has, so, we will have to manaully calcuate the paost count while cinverting it to dto . 
    CategoryDto toDto(Category category); // convert entity to dto (to sent data to url or api request) . 

    Category toEntity(CreateCategoryRequest createCategoryRequest); // convert dto ( CreateCategoryRequest) to entity (to extract data from API request) . 

    @Named("calculatePostCount")
    default long calculatePostCount(List<Post> posts) { // method to calculate post count . 
        if(null == posts) {
            return 0;
        }
        return posts.stream()
                .filter(post -> PostStatus.PUBLISHED.equals(post.getStatus()))
                .count();
    }
}
