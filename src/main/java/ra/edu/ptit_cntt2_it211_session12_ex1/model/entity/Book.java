package ra.edu.ptit_cntt2_it211_session12_ex1.model.entity;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Book {
    private Long id;
    private String title;
    private String author;
    private Double price;
}
