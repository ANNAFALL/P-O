package sn.unchk.springbootapp.DTO;

import lombok.NonNull;
import org.antlr.v4.runtime.misc.NotNull;

public record CreateClientDTO(String firstname,String lastname,String email){
}
