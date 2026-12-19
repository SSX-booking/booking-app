package mate.academy.bookingapp.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Optional;
import mate.academy.bookingapp.model.Accommodation;
import mate.academy.bookingapp.repository.accommodation.AccommodationRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class AccommodationRepositoryTest {

    private static final Long ACCOMMODATION_ID = 1L;
    private static final String NAME = "New Hotel";
    private static final Long NON_EXISTING_ID = 999L;
    private static final String NON_EXISTING_NAME = "Non Existing";

    @Autowired
    private AccommodationRepository accommodationRepository;

    @Test
    @Sql(scripts = {"classpath:database/accommodation/delete-all-accommodations.sql",
            "classpath:database/accommodation/insert-one-accommodation.sql"},
            executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    public void findById_ExistingId_ReturnsAccommodation() {
        Optional<Accommodation> accommodation = accommodationRepository.findById(ACCOMMODATION_ID);

        assertTrue(accommodation.isPresent());
        assertEquals(ACCOMMODATION_ID, accommodation.get().getId());
        assertEquals(NAME, accommodation.get().getName());
        assertNotNull(accommodation.get().getLocation());
        assertNotNull(accommodation.get().getAmenities());
    }

    @Test
    @Sql(scripts = {"classpath:database/accommodation/delete-all-accommodations.sql"},
            executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    public void findById_NonExistingId_ReturnsEmpty() {
        Optional<Accommodation> accommodation = accommodationRepository.findById(NON_EXISTING_ID);
        assertTrue(accommodation.isEmpty());
    }

    @Test
    @Sql(scripts = {"classpath:database/accommodation/delete-all-accommodations.sql",
            "classpath:database/accommodation/insert-one-accommodation.sql"},
            executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    public void existsByName_ExistingName_ReturnsTrue() {
        assertTrue(accommodationRepository.existsByName(NAME));
    }

    @Test
    @Sql(scripts = {"classpath:database/accommodation/delete-all-accommodations.sql"},
            executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    public void existsByName_NonExistingName_ReturnsFalse() {
        assertFalse(accommodationRepository.existsByName(NON_EXISTING_NAME));
    }
}

