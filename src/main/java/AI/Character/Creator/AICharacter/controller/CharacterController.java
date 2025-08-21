package AI.Character.Creator.AICharacter.controller;

import AI.Character.Creator.AICharacter.model.Character;
import AI.Character.Creator.AICharacter.repository.characterRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.List;
import java.util.Locale;

@Controller
@RequestMapping("/characters")
public class CharacterController {

    @Autowired
    private characterRepository characterRepository;

    @Autowired
    private MessageSource messageSource;

    // Rota para exibir o formulário de cadastro
    @GetMapping("/new")
    public String showForm(Character character) {
        return "characterForm";
    }

    // Rota para exibir a lista de personagens
    @GetMapping
    public String showCharacters(Model model) {
        List<AI.Character.Creator.AICharacter.model.Character> characters = characterRepository.findAll();
        model.addAttribute("characters", characters);
        return "characterList";
    }

    // Rota para salvar o personagem
    @PostMapping("/save")
    public String saveCharacter(@Valid @ModelAttribute Character character, BindingResult result, Locale locale) {
        if (result.hasErrors()) {
            return "characterForm";
        }
        characterRepository.save(character);
        return "redirect:/characters";
    }
}
