package com.sila.modules.video.dto;

import com.sila.modules.course.dto.CourseResponse;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class VideoListResponse {

  @Schema(requiredMode = Schema.RequiredMode.REQUIRED)
  private Long id;

  @Schema(requiredMode = Schema.RequiredMode.REQUIRED)
  private String title;

  @Schema(requiredMode = Schema.RequiredMode.REQUIRED)
  private String publicId;

  @Schema(requiredMode = Schema.RequiredMode.REQUIRED)
  private Integer duration;

  @Schema(requiredMode = Schema.RequiredMode.REQUIRED)
  private CourseResponse course;
}
