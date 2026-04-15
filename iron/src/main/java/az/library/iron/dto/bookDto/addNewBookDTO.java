package az.library.iron.dto.bookDto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class addNewBookDTO {

    private String isbn;
    private String title;

}
