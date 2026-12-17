package adicionales;

import java.awt.BorderLayout;

import java.awt.Font;

import java.awt.KeyEventDispatcher;

import java.awt.KeyboardFocusManager;

import java.awt.event.KeyEvent;

import java.util.HashMap;

import java.util.Map;

import javax.sound.midi.MidiChannel;

import javax.sound.midi.MidiSystem;

import javax.sound.midi.MidiUnavailableException;

import javax.sound.midi.Soundbank;

import javax.sound.midi.Synthesizer;

import javax.swing.JComboBox;

import javax.swing.JFrame;

import javax.swing.JLabel;

import javax.swing.JOptionPane;

import javax.swing.JPanel;

import javax.swing.JTextArea;

import javax.swing.SwingUtilities;

public class PianoVirtual extends JFrame {

	private Synthesizer synthesizer;

	private MidiChannel channel;

	private final Map<Character, Integer> keyToNoteMap = new HashMap<>();

	private final Map<Character, Boolean> keyState = new HashMap<>();

	public PianoVirtual() {

		super("PIANO VIRTUAL INTERACTIVO");

		initMidi();

		initKeyMap();

		initUI();

		initGlobalKeyListener();

	}

	private void initMidi() {

		try {

			synthesizer = MidiSystem.getSynthesizer();

			synthesizer.open();

			// Forzar la carga de instrumentos si el sintetizador no los cargó
			// automáticamente

			Soundbank defaultSoundbank = synthesizer.getDefaultSoundbank();

			if (defaultSoundbank != null) {

				synthesizer.loadAllInstruments(defaultSoundbank);

			}

			MidiChannel[] channels = synthesizer.getChannels();

			if (channels != null && channels.length > 0) {

				channel = channels[0]; // Usar canal 0

			}

		} catch (MidiUnavailableException e) {

			e.printStackTrace();

			JOptionPane.showMessageDialog(this, "Error al inicializar el sistema MIDI.", "Error",

					JOptionPane.ERROR_MESSAGE);

		}

	}

	private void initKeyMap() {

		// Teclas blancas (Escala diatónica)

		keyToNoteMap.put('a', 60); // C4 (DO)

		keyToNoteMap.put('s', 62); // D4 (RE)

		keyToNoteMap.put('d', 64); // E4 (MI)

		keyToNoteMap.put('f', 65); // F4 (FA)

		keyToNoteMap.put('g', 67); // G4 (SOL)

		keyToNoteMap.put('h', 69); // A4 (LA)

		keyToNoteMap.put('j', 71); // B4 (SI)

		keyToNoteMap.put('k', 72); // C5 (DO ALTO)

		keyToNoteMap.put('l', 74); // D5 (RE ALTO)

		// Teclas negras (Sostenidos)

		keyToNoteMap.put('w', 61); // C#4

		keyToNoteMap.put('e', 63); // D#4

		keyToNoteMap.put('t', 66); // F#4

		keyToNoteMap.put('y', 68); // G#4

		keyToNoteMap.put('u', 70); // A#4

		keyToNoteMap.put('o', 73); // C#5

	}

	private void initUI() {

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		setSize(500, 300);

		setLocationRelativeTo(null);

		setLayout(new BorderLayout());

		// Panel superior con combo de selección

		JPanel topPanel = new JPanel();

		topPanel.add(new JLabel("Selecciona instrumento: "));

		String[] instrumentos = { "Piano Acústico (Grand Piano)", "Piano Eléctrico 1 (Rhodes)",

				"Piano Eléctrico 2 (Chorus)", "Órgano de Tubos (Church Organ)", "Órgano Electrónico (Rock Organ)",

				"Acordeón", "Sintetizador (Square Lead)", "Guitarra Acústica" };

		int[] programCodes = { 0, 4, 5, 19, 18, 21, 80, 25 };

		JComboBox<String> instrumentSelector = new JComboBox<>(instrumentos);

		instrumentSelector.setFocusable(false); // No roba foco

		instrumentSelector.addActionListener(e -> {

			int selectedIndex = instrumentSelector.getSelectedIndex();

			if (channel != null) {

				channel.programChange(programCodes[selectedIndex]);

			}

		});

		topPanel.add(instrumentSelector);

		add(topPanel, BorderLayout.NORTH);

		// Texto informativo

		JTextArea infoText = new JTextArea();

		infoText.setEditable(false);

		infoText.setFocusable(false); // EVITA QUE EL TEXTO ROBE EL FOCO

		infoText.setFont(new Font("Monospaced", Font.PLAIN, 13));

		infoText.setText(

				"   ¡Toca el piano usando tu teclado!\n\n" +

						"   Teclas Blancas: [A] [S] [D] [F] [G] [H] [J] [K] [L]\n" +

						"   Teclas Negras:  [W] [E]     [T] [Y] [U]     [O]\n");

		add(infoText, BorderLayout.CENTER);

	}

	// Capturador global de eventos de teclado

	private void initGlobalKeyListener() {

		KeyboardFocusManager.getCurrentKeyboardFocusManager().addKeyEventDispatcher(new KeyEventDispatcher() {

			@Override

			public boolean dispatchKeyEvent(KeyEvent e) {

				char key = Character.toLowerCase(e.getKeyChar());

				if (keyToNoteMap.containsKey(key)) {

					int note = keyToNoteMap.get(key);

					if (e.getID() == KeyEvent.KEY_PRESSED) {

						if (!keyState.getOrDefault(key, false)) {

							keyState.put(key, true);

							if (channel != null) {

								channel.noteOn(note, 100); // Toca la nota con volumen 100

							}

						}

					} else if (e.getID() == KeyEvent.KEY_RELEASED) {

						keyState.put(key, false);

						if (channel != null) {

							channel.noteOff(note); // Apaga la nota al soltar

						}

					}

				}

				return false; // Permite que otros eventos continúen normalmente

			}

		});

	}

	public static void main(String[] args) {

		SwingUtilities.invokeLater(() -> {

			PianoVirtual piano = new PianoVirtual();

			piano.setVisible(true);

		});

	}

}
