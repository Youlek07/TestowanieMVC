package test;

import main.Controller;
import main.View;
import main.ZadanieRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ControllerTest {

    @Mock
    private ZadanieRepository mockRepo;

    @Mock
    private View mockView;

    @InjectMocks
    private Controller controller;

    @Test
    void testDodajPoprawne() {
        when(mockView.getNoweZadanieText()).thenReturn("Nowe");
        when(mockRepo.pobierzWszystkie()).thenReturn(List.of());

        controller.new DodajListener().actionPerformed(null);

        verify(mockRepo).dodajZadanie("Nowe");
        verify(mockView, atLeastOnce()).setLista(any());
    }

    @Test
    void testWalidacjaBlad() {
        when(mockView.getNoweZadanieText()).thenReturn("");

        controller.new DodajListener().actionPerformed(null);

        verify(mockView).showError("Treść nie może być pusta!");
        verify(mockRepo, never()).dodajZadanie(any());
    }

    @Test
    void testBladBazy() {
        when(mockView.getNoweZadanieText()).thenReturn("Test");

        doThrow(new RuntimeException()).when(mockRepo).dodajZadanie("Test");

        controller.new DodajListener().actionPerformed(null);

        verify(mockView).showError("Błąd połączenia z bazą!");
    }
}
