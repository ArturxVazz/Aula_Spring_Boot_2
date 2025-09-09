package br.senac.tads.dsw.dados_pessoais.Service;

import br.senac.tads.dsw.dados_pessoais.Dto.PessoaDto;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PessoaService {
    private Map<String, PessoaDto> mapPessoas = new HashMap<>();

    public PessoaService() {
        mapPessoas.put("fulano",
                new PessoaDto("ArturxVazz", "Artur Silva Vaz",
                        LocalDate.parse("2005-06-07"),
                        "vazs.artur@gmail.com",
                        "1191670706",
                        List.of("Futebol", "Basquete"),
                        "abcde"));

        mapPessoas.put("ciclano",
                new PessoaDto("Ciclano123", "Carlos Pereira",
                        LocalDate.parse("1999-03-15"),
                        "carlos.pereira@email.com",
                        "11987654321",
                        List.of("Música", "Viagem"),
                        "12345"));

        mapPessoas.put("beltrano",
                new PessoaDto("BeltranoDev", "Mariana Souza",
                        LocalDate.parse("2002-11-20"),
                        "mariana.souza@email.com",
                        "11911223344",
                        List.of("Tecnologia", "Cinema"),
                        "senha123"));



    }

    public List<PessoaDto> listOfPeople (){
         return new ArrayList<>(mapPessoas.values());
    }

    public PessoaDto findByUsername(String Username){
        return mapPessoas.get(Username);
    }

    public PessoaDto addNew (PessoaDto dto){
        return null;
    }

    public PessoaDto update (String username, PessoaDto dto){
        return null;
    }

    public void delete(String username){

    }



}