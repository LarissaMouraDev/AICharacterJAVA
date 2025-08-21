package AI.Character.Creator.AICharacter.repository;

import AI.Character.Creator.AICharacter.model.Character;
import org.springframework.data.jpa.repository.JpaRepository;

public interface characterRepository extends JpaRepository<Character, Long> {
}
