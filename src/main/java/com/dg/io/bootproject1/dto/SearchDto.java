package com.dg.io.bootproject1.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

// 재활용
// 사업자 등록 주소 db로 가져가기
// 검증은 북마크 요청(@Valid)에만 적용된다. 길이는 DB 컬럼(255)에 맞춤
public record SearchDto(@NotBlank @Size(max = 255) String title,
                        @NotNull @Size(max = 255) String address,
                        @Size(max = 255) String mapx,
                        @Size(max = 255) String mapy) {
}
