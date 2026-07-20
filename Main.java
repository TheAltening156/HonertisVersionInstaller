import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Insets;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

import org.json.JSONObject;
import org.json.JSONWriter;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class Main{
	public static Main INSTANCE = null;
	public JTextArea where;
	public static String IMAGEB64 = "data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAEAAAABACAYAAACqaXHeAAAOC0lEQVR4Xt2bCVRURxaGCxBUXEDANW4IgiKgiKzGuKCCChjZggujJlHcQBQhIG7soLhGQdy3IILiGqPRZNSY6MmcLGJMIhOjMyYuaDTRGBWBf2691922r1vohg7C1Dn/aaCr69X96t66t14/GJO0Im+45b2B7I29UbK6M8qWNQcy9UmMpEcyBDJMSK8B6bZAWm8g1YXkRnKvlyojlZBySO5SexXtyGgYH/RF9j5vVHwwANjgCKzqCCwzVgJArxlNSK3JeEsyvhepL13EVeWi9VUVpGyS8YvG+8P4sB+OHxwF7B0O7OwPrCfjVrYHljaVrTxXIzK+BakDAbCRrX4/1OfVf5mOpypDOOyPbAIADqBwKLDdA8juAaxoQwAaKwHg7t+KjO9Mxts1uNWXKltuvBup4hABODAS2DME2EpGrbUGlpsRAEOl+DciAOYy97enQZzREFdfLh4O7orVP+QL7PcBdg8CNtPKrukKZNFml2lQBYCG6f7KyuEASgT3JwC0AeKFDbCZ0gaoFAIZ/x8hwFXCAZQp4n8YsMMTyCHjVrYj928iM1wOQN0mWL9TYHUq4wCgiH8vYBut6LruFP/msviXA5ClwUyeBi0IQNcGmQZVxOTxX6QU/+9byuK/kZLxUi+gFJlOG2WaA4lvhg0UggCAu3+V8a8s/je+GfK9oKMsFBwbLgQmd3+e/3dQ/s/pSfHfVhL/Ui/gmYGHAqXJjE6yklgZQgPaE5iQ/kbI8j9taGtfFv9qIGQ0FdOiAIF7Ag8Hvic0oI2Ryd0/byCwyUlN/n+ZpBB4OHQX64M0GqehQGCC+w8T6/9cmvyq1yQHoKqkHA58T6D0mGFFojSa3odEhVIaQUinC6WpufjLlOZRvaSfqalYkcz9t9FEs20l9b/UYHWSQ6DPLDWlQVs/xXyT23jP4gbe63QDsd3o1eEGlrj8qXJx9apEgvMdxNrfQEwPVcX2vIE4p5tIcnuq5rPai/HTX95AWfrrRvFPK6mS/qoTQVhKmWEq+xxmbDw83bzgM9wP3sP8hNf2XRnetT4jeEOKWwVSyEhuqHQyXClu5fA0i4WruxN8vP2FMRSisYZ6+aB1q06I6XMN6TrwBFbgJXN/2sBW02a2rIVsRaVGVqFlFC5h7CN4jXDEufOf4979e3jw4A+ZHmBRYgxC6P0k56fkCX/R6pUh2b1cBuLFCSUTAEs2E1+c+wyPHj1SGucPPHz4ALdu3YT/6BGYY/2zbgDw4odXf/z4K5S/8vO/GkPVaSkpgd1E1w72KCm5DHUtPTMRfqwQ8b1uIa7PTSxwvo8lriKIFHe5R4gTSnYtR2cCcPG7C9JhhPb48V8IChqDqG46ArDrdXH3f99Kg/SnRlmk8ewEklLjpXNVtLSMJAxh6zHT8ivMsP0acxxKhDhe2O8PJLo+plV/JoDgE5IDKC7+RjqM0LhXBBKAOboCwM/+Ob1E989qCe3dn+TPCrBpS7Z0roqWnpEMZ5aMcRZFGNtxHyZbncSMnl8j2vEK4vvexqJ+DwjEEyEskl2f1S2Ajb3Fmx9891/G3V+T9KcCoLAaAKmwZlHwbboWI0xWYnSbTRjbuQjvWJ/GLLtizOt9DfP73sFiyhR8j+jIZtQdAJ76eO2fZaq9+2sDoDWbhCH6SRhgOB+DjRPh02olxrTbhvFdDmGKzVlE9rqE2D7XMd/pDtqxKXUHgLv+cgtZ8aOl+2sOIA0GLBgDWBzc9aLgYRCNAUbx8GqegpHmaxDYYSfCun6IcNvziLS7hKaUSouLv5UOIzSdA+D3/fjJryarrw0AxvzhyaLhxiLgphcJd/0oeBrMwxuNEzC0RRp8LdYh+LU8hHU5Sn1HEgD1WUDnAIRTHy98tIx9bQBkCAB84MHmwJUAcCmD6N8oBgObLMSwlhkYZbaO+rpUC0BnaVAwvAYrrz0AbwGAG5v9gty5eFjoR+N1wzgMNFxEfbsQgGLpMEKTA4i0/EkwQF0xpY2Y1CBtpQmAlJRkMsocJiwAzdibKmpOakHi77dkgdSX4cKFqjzgTUzveBFJrk/VFlPaqE4A7Ny5E1PDp2L27IhqFUkKp74lJSXSYYQmBzDR7DTinUpViiltQdQJgPLycjx79kwrVVZWSocRmjwExrB8RPS4iHkO/6HUeZeKqYdiMaWoKjUDoRMAftVUgrpscgCD2XL8o9MxTLP6ElE9LiPW4VckON3D4n5/CqHBD1WagGigAALgwhIQYLoTE9p8iHc7ncVMqwuY2/MK4hzpsNWXDlv9HmkEotYA+GnQl9yxrgE4sXnwM8xFkHEexpkexqS2n2Bq5/OIsP4O0XZXCcQtAvG7CgjpvYhaAchglcLrSJb3SgCM0svBGIPtCDbag1Dj/ZjQ6igmt/snwrt8iYjul56DcLovhEaiyxOCUSbASBZuzFTUFkAF0lk5vNl2ApAjnauiXb9+HT/++KNwv0AT8b4PHz6UDiM0OQBnKqv9WC7epGsH6uUhyCAfIUaFGNvsAMLMPsLb7U+JIMgjeGjwPWJ+nztYSF7BYfBDV6LL45oDyCBx41PZE3ixTVUCSElJEXI7Y0akRtWI96uuDgiganIBRrPNlA12IJB9QCIIersRbLAHIY33YmzzgwII7hFTO53DjG7fYrbND4ju+TNi7X8R9or43qW1AVCJNFaGRPYAb7B12LxlvXSuiiaeBQahH5tFKzejCs1EXzZdAFB1JRhAFWQirf42BLBdgvEKcW/Ql4Ew2ovQZvsx3vRDTGx9grziNME4j+mWX2GWVbEQJrUAQDHEHmMhu0OTWV4lALEU9hJKX/lZQL0iaXefpRGA/iyNjN9JEldfRRwEeYQQGoYFeKvJPvKKAwKMMPNjmNjmJCa3/bTmALj7J7M/Ec9+oVVLIwC50rkqmuYAIgQv0QTAALZU1eiXiYPQzycYexBMMLhncCChxkU1AyC6/zNy/98Rw36CPVtU5wAGktcFsd2qxlYnDkMAIkKpBYAyLGa/YS77Hra0I2/eskE6V0XTBoAL7QPVAwjEILaCAOSrGqilagwglT0V4n82K0Y3Fq0TAPweAX/VDMDKVw3gCQG4jUj2LSzZ3FoBEG6O0AbI7w24sSjq26RaAIPrB4BS8oALNfYAueHijZE58GQxtLvHUd+29R9AGoXAItkeYMPe0xiAaPTzFRcNn4fXWTxtbIvJMF40WTUEADwL/IFYdgUONHFNsoA7ubdoeBQ8KGz4issNH8JSMZxlwYetpr4O1dwTfMUAuMQ64BES2A3auTM1ADBcuCvM1Z88ZgAdZwexJVRGpwmGj2Br6FSZS/X9RurrXP8ByDPBEnafVnENtmx7eQhkZqaTUb5UMi+g1V5Ek0/GUJZBh6gVdJJcKxjuT3U9P9hwMeaK7y5dlA4jtCdPHiMoOOjVZgE5AO4FvBweToehFavTcffuXdy+ffu5Sm+jlJSwIB6t2FgyOlPh5qNYNq32BjrQbBGMHiMra/krYx44depT/Pbbi+OV3inFtWvXMMp3BIXMqlcLQIQgHofHsyK0s7CEo+1A9LJxh51NP/S06UtyFn42N+1Au/4cMjpHttqbyOitwklOrOf5gUas6TkEGxaAbp0dYW/rSeM9lz3Jrrs7zI16UsisrQ8ARC9YrHcP0ewy3mVnEEyT8mHv0wplkqtnUoxnkauvgq/eelrtrUqrvUt2kFE9zIzW20qgNhEw9eLhonIKrKFqBUAO4XlGuIpp7Bx5xEEafJewyvzIqrzSLzNaWbzGr07Sz9RUOgDAM4L8aFxKdcEPmEKeMI4dkE30A42MflWqNQAuuRcksYfC8TiCyuNJ7CRCaW/QRZz+ndIJAC6+IfLymFeH0ezfCGdfYAI7ghBWQBfSncvqWjoEwDdEuRf8Sl5wAZMbgBdwAGVSY2oqqRfw5wbruReUcwAlCiP41+Ry8a/N5eJPjij/Lv9KXfK1unQvmMW+ob3gRH32gisssxFyhAckjMRnBJc2J7UUH3tdxp8eMVcS/70VvWci68OfLOEPVvFHa/kTJvyfKQzIC/TJC/TuYq7eZcoIZyktHqL6YI/04vVBuYyMcs9qi4qsDsDyLsBKK2CVLbDajtQLWGNPchC12l78+yr+UKWN2HdFV/ocf8SuPcFpQ0DMKpFhQl7Q/AHim/4Xs4y+wkTD4wg12Cfcg+N3awWpTqauVUnyEP53cI0jste5ADmeQO5AYKMXsHk4sMUH2DqCNFLUFvp5szewaRj1GSL2zekPZLsDa50JUm8R0AqbCmR2e4zETqWIaf89wi1OI8z0EEKbFyCkST6CDfnt6ry/F4Z8bC59mZT/xldf3jYMhvF2fxzPCwHyxwGFYcDeSUDR28D+d56L/75vMr03ESgIE/vyz+wKBOjzAiQOJ3dQJdb2L8Nyl9+R1Ocq5tn9C9OsP8akzgcwoV0hxprtQUgzGQj5xKQG1FQyAzngoEY0Pl0j2Oi5+O/03gkqzJopAPB2YCqMD4Yj+2gkKo7PAT6OBk7ME3VSJv4z//vxucCxKID64shM4NA04MAUEU7BBGB3aCV2BJRjo98jrPa+idRBlxDvcRaz+x5HuN0hTLYswngC8VbLfGFSwupIDamp9EXDgxvvFiDza4SainrLJL8yxDg/l675ovHK7ZM4uJ2aj+wzC1Dy2SKUkaCsMwtJC4DTCQD1w6dxwCexIpxjBO5oBHB4OnnMlArsmfgE28bdw7rAq1jq+w0WDz2LGM8TmNXnCN6x3o/xbQuFSSrCQWqMtuIr3ygPwU12I9QkH+MsCjjo8gntC3+i19xxrQvEmFdq/wOTG9g1Q0M+EAAAAABJRU5ErkJggg==";
	
	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> (INSTANCE = new Main()).createWindow());
	}
	
	public JFrame createWindow() {
		try {
			UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
		} catch (Exception ignored) {
		}
		JFrame frame = new JFrame("Honertis Installer");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(408,242);
		frame.setLocationRelativeTo(null);
		frame.setResizable(false);
		frame.setUndecorated(false);
		JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
	
		JPanel topPanel = new JPanel();
		topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
		
		JLabel version = new JLabel("Version to install");
		//label.setName("Test");
		version.setBounds(2, 5, 385, 42);
		version.setFont(new Font("Dialog", 1, 18));
		version.setHorizontalAlignment(0);
		version.setPreferredSize(new Dimension(385, 42));
		
		JComboBox<String> versionBox = new JComboBox<>();
		//versionBox.addItem("Honertis v1.9");
		for (String versions : getTagsVersions()) 
			versionBox.addItem("Honertis v" + versions);
		
		versionBox.setPreferredSize(new Dimension(150, 25));
		versionBox.setMaximumSize(new Dimension(150, 25));
		
		versionBox.setAlignmentX(JComboBox.CENTER_ALIGNMENT);
		
		
		where = new JTextArea();
		updateText((String)versionBox.getSelectedItem());
		where.setBounds(15, 66, 365, 44);
		where.setEditable(false);
		where.setEnabled(true);
        where.setFont(new Font("Dialog", 0, 12));
        where.setLineWrap(true);
        where.setOpaque(false);
        where.setPreferredSize(new Dimension(365, 44));
		where.setWrapStyleWord(true);
		
		where.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 0));
		version.setAlignmentX(JLabel.CENTER_ALIGNMENT);
		where.setAlignmentX(JLabel.CENTER_ALIGNMENT);
		
		versionBox.addActionListener(e -> {
			String selected = (String) versionBox.getSelectedItem();
			updateText(selected);
		});
		
		topPanel.add(Box.createRigidArea(new Dimension(0, 5)));
		topPanel.add(version);
		topPanel.add(Box.createRigidArea(new Dimension(0, 5)));
		topPanel.add(versionBox);
		topPanel.add(Box.createRigidArea(new Dimension(0, 10)));
		topPanel.add(where);
		
		JPanel mcFolderPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
		
		JTextField mcDir = new JTextField(getMinecraft() + "");//new File(getAppData(), ".minecraft") + "");
		mcDir.setBounds(62, 114, 287, 20);
        mcDir.setEditable(false);
        mcDir.setPreferredSize(new Dimension(287, 20));

        JButton button = new JButton("...");
        button.setBounds(350, 114, 25, 20);
        button.setMargin(new Insets(2, 2, 2, 2));
        button.setPreferredSize(new Dimension(25, 20));
        
		mcFolderPanel.add(new JLabel("Folder"));
		mcFolderPanel.add(Box.createRigidArea(new Dimension(5, 0)));
		mcFolderPanel.add(mcDir);
		mcFolderPanel.add(Box.createRigidArea(new Dimension(-10,0)));
		mcFolderPanel.add(button);
		
		button.addActionListener(e -> {
			File dirMc = new File(mcDir.getText());
			JFileChooser jfc = new JFileChooser(dirMc);
			jfc.setFileSelectionMode(1);
			jfc.setAcceptAllFileFilterUsed(false);
			if (jfc.showOpenDialog(frame) == 0) {
				File dir = jfc.getSelectedFile();
				mcDir.setText(dir.getPath());
			}
		});
		
		JButton installButton = new JButton("Install");
		JButton cancelButton = new JButton("Cancel");
		
		installButton.setPreferredSize(new Dimension(100,26));
		cancelButton.setPreferredSize(new Dimension(100,26));

		JPanel buttonPanel = new JPanel();
		buttonPanel.add(installButton);
		buttonPanel.add(cancelButton);
	
		installButton.addActionListener(e -> {
			installVersion((String)versionBox.getSelectedItem());
			try {
				updateLauncherJson(getMinecraft(), ((String) versionBox.getSelectedItem()).replace("Honertis v", "Honertis "));
			} catch (IOException | ParseException e1) {
				e1.printStackTrace();
			}
		});

		cancelButton.addActionListener(e -> {
			System.exit(0);
		});
		mainPanel.setLayout(new BorderLayout());
		mainPanel.add(topPanel, BorderLayout.NORTH);
		mainPanel.add(mcFolderPanel, BorderLayout.CENTER);
		mainPanel.add(buttonPanel, BorderLayout.SOUTH);
	
		frame.add(mainPanel);
		frame.setVisible(true);
		return frame;
	}
	
	public File workdir;
	
	private void installVersion(String selectedVersion) {
		selectedVersion = selectedVersion.replace("Honertis v", "");
		getMinecraft().mkdirs();
		workdir = new File(getMinecraft(), "versions");
		workdir.mkdirs();
		File zipFile = new File(workdir, "Honertis" + selectedVersion + ".zip");
		
		try {
			download("https://github.com/TheAltening156/Honertis/releases/download/" + selectedVersion
					+ "/Honertis." + selectedVersion + ".zip", zipFile);
		} catch (IOException e) {
			System.err.println("[Error] Unable to install Honertis" + selectedVersion + ".zip");
			e.printStackTrace();
		}
		
		try {
			extractFromZip(zipFile, workdir, "Honertis " + selectedVersion + "/Honertis " + selectedVersion + ".jar");
			extractFromZip(zipFile, workdir, "Honertis " + selectedVersion + "/Honertis " + selectedVersion + ".json");
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		if (zipFile.exists())
			zipFile.delete();
	}
	
	private static void updateLauncherJson(File dirMc, String mcVerOf) throws IOException, ParseException {
		boolean jsonUpdated = false;
		File fileJson = new File(dirMc, "launcher_profiles.json");
		if (fileJson.exists() && fileJson.isFile()) {
			updateLauncherJson(dirMc, mcVerOf, fileJson);
			jsonUpdated = true;
		}
		File fileJsonMs = new File(dirMc, "launcher_profiles_microsoft_store.json");
		if (fileJsonMs.exists() && fileJsonMs.isFile()) {
			updateLauncherJson(dirMc, mcVerOf, fileJsonMs);
			jsonUpdated = true;
		}
		if (!jsonUpdated) {
			showErrorMessage("File not found: " + fileJson);
			showErrorMessage("File not found: " + fileJsonMs);
			throw new RuntimeException("QUIET");
		}
	}

	private static Object formatDateMs(Date date) {
		SimpleDateFormat dateFormat = new SimpleDateFormat("YYYY-MM-dd'T'HH:mm:ss.SSS'Z'");
		String str = dateFormat.format(date);
		return str;
	}
		
	private static String DEFAULT_JVM_ARGS = "-Xmx2G -XX:+UnlockExperimentalVMOptions -XX:+UseG1GC -XX:G1NewSizePercent=20 -XX:G1ReservePercent=20 -XX:MaxGCPauseMillis=50 -XX:G1HeapRegionSize=32M";
	private static void updateLauncherJson(File dirMc, String mcVerOf, File fileJson)
			throws IOException, ParseException {
		String json = readFile(fileJson, "UTF-8");
		JSONObject root = (JSONObject) new JSONObject(json);
		JSONObject profiles = (JSONObject) root.optJSONObject("profiles");
		if (profiles == null) {
			profiles = new JSONObject();
		    root.put("profiles", profiles);
		}
		JSONObject prof = (JSONObject) profiles.optJSONObject("Honertis");
		if (prof == null) {
			prof = new JSONObject();
			prof.put("name", "Honertis");
			prof.put("created", formatDateMs(new Date()));
			profiles.put("Honertis", prof);
		}
		prof.put("type", "custom");
		prof.put("lastVersionId", mcVerOf);
		prof.put("lastUsed", formatDateMs(new Date()));
		prof.put("icon", IMAGEB64);
		Object jvmArgs = prof.opt("javaArgs");
		if (jvmArgs == null)
			jvmArgs = DEFAULT_JVM_ARGS;
		if (jvmArgs instanceof String) {
			String jvmArgsStr = (String) jvmArgs;
			if (!jvmArgsStr.contains("net.minecraft.client.main.Main")) {
				jvmArgsStr = String.valueOf(jvmArgsStr);
				prof.put("javaArgs", jvmArgsStr);
			}
		} else {
			prof.put("javaArgs", DEFAULT_JVM_ARGS);
		}
		root.put("selectedProfile", "Honertis");
		FileOutputStream fosJson = new FileOutputStream(fileJson);
		OutputStreamWriter oswJson = new OutputStreamWriter(fosJson, "UTF-8");
		oswJson.write(root.toString(2));
		/*JSONWriter jw = new JSONWriter(oswJson);
		jw.writeObject(root);*/
		oswJson.flush();
		oswJson.close();
	}

	public static String readFile(File file, String encoding) throws IOException {
		FileInputStream fin = new FileInputStream(file);
		return readText(fin, encoding);
	}

	public static String readText(InputStream in, String encoding) throws IOException {
		InputStreamReader inr = new InputStreamReader(in, encoding);
		BufferedReader br = new BufferedReader(inr);
		StringBuffer sb = new StringBuffer();
		while (true) {
			String line = br.readLine();
			if (line == null)
				break;
			sb.append(line);
			sb.append("\n");
		}
		br.close();
		inr.close();
		in.close();
		return sb.toString();
	}
	public static void showMessage(String msg) {
		JOptionPane.showMessageDialog(null, msg, "Honertis", 1);
	}

	public static void showErrorMessage(String msg) {
		JOptionPane.showMessageDialog(null, msg, "Error", 0);
	}
	
	public static void extractFromZip(File zipFilePath, File outputDir, String specificFile) throws IOException {
		try (ZipInputStream zis = new ZipInputStream(new FileInputStream(zipFilePath))) {
			ZipEntry entry;

			byte[] buffer = new byte[8192];
			while ((entry = zis.getNextEntry()) != null) {
				if (entry.isDirectory()) {
					zis.closeEntry();
					continue;
				}

				if (specificFile != null && !entry.getName().equals(specificFile)) {
					zis.closeEntry();
					continue;
				}

				File outFile = (specificFile != null) ? new File(outputDir, specificFile)
						: new File(outputDir, entry.getName());
				outFile.getParentFile().mkdirs();

				try (FileOutputStream fos = new FileOutputStream(outFile)) {
					int len;
					while ((len = zis.read(buffer)) > 0) {
						fos.write(buffer, 0, len);
					}
				}
				zis.closeEntry();
				if (specificFile != null) {
					return;
				}
			}
		}
		if (specificFile != null) {
			throw new FileNotFoundException("Fichier " + specificFile + " introuvable dans le zip.");
		}
	}
	
	public static void download(String url, File dest) throws IOException {
		try (InputStream in = new URL(url).openStream()) {
			Files.copy(in, dest.toPath(), StandardCopyOption.REPLACE_EXISTING);
		}
	}
	
	public static String[] getTagsVersions() {
		try {
			String urlString = String.format("https://api.github.com/repos/%s/%s/tags", "TheAltening156", "Honertis");
			URL url = new URL(urlString);
			HttpURLConnection conn = (HttpURLConnection) url.openConnection();

			conn.setRequestMethod("GET");
			conn.setRequestProperty("Accept", "application/vnd.github.v3+json");

			int responseCode = conn.getResponseCode();
			if (responseCode == 200) {
				BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
				StringBuilder content = new StringBuilder();
				String inputLine;
				while ((inputLine = in.readLine()) != null)
					content.append(inputLine);
				in.close();
				conn.disconnect();

				JsonArray tagsArray = JsonParser.parseString(content.toString()).getAsJsonArray();
				List<String> tagList = new ArrayList<String>();
				for (JsonElement tagElement : tagsArray) {
					JsonObject tagObj = tagElement.getAsJsonObject();
					String tagName = tagObj.get("name").getAsString();
					if (tagName.contains("Honertis") || tagName.equals("1.3"))
						continue;

					tagList.add(tagName);
				}
				tagList.sort((a, b) -> {
					Version va = Version.parse(a);
					Version vb = Version.parse(b);
					if (va.major != vb.major) return Integer.compare(vb.major, vb.minor);
					if (va.minor != vb.minor) return Integer.compare(vb.minor, vb.minor);
					return Integer.compare(vb.update, va.update);
				});
				return tagList.toArray(new String[] { "1.9" });
			} else {
				System.out.println("[Launcher] Failed to fetch tags. Response code: " + responseCode);
				return new String[] { "1.9" };
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return new String[] { "1.9" };
	}
	
	static class Version {
	    int major;
	    int minor;
	    int update;

	    static Version parse(String s) {
	        Version v = new Version();

	        String[] parts = s.split("U");
	        String[] main = parts[0].split("\\.");

	        v.major = Integer.parseInt(main[0]);
	        v.minor = main.length > 1 ? Integer.parseInt(main[1]) : 0;
	        v.update = parts.length > 1 ? Integer.parseInt(parts[1]) : 0;

	        return v;
	    }
	}
	
	public static File getMinecraft() {
		EnumOS os = getOSType();
		String userHome = System.getProperty("user.home");
		if (os == EnumOS.LINUX)
			return new File(userHome, ".minecraft");
		if (os == EnumOS.WINDOWS) {
			String applicationData = System.getenv("APPDATA");
			String folder = applicationData == null ? userHome : applicationData;
			return new File(folder, ".minecraft");
		}
		if (os == EnumOS.MACOS)
			return new File(new File(new File(userHome, "Library"), "Application Support"), "minecraft");
		return new File(userHome, "minecraft");
	}
	
	public static EnumOS getOSType() {
		String s = System.getProperty("os.name").toLowerCase();
		return s.contains("win") ? EnumOS.WINDOWS
				: (s.contains("mac") ? EnumOS.MACOS
						: (s.contains("solaris") ? EnumOS.SOLARIS
								: (s.contains("sunos") ? EnumOS.SOLARIS
										: (s.contains("linux") ? EnumOS.LINUX
												: (s.contains("unix") ? EnumOS.LINUX : EnumOS.UNKNOWN)))));
	}
	
	public enum EnumOS {
		WINDOWS, MACOS, LINUX, SOLARIS, UNKNOWN;
	}
	
	public void updateText(String version) {
		if (version == null) version = "xx";
		where.setText("This will install Honertis in the official Minecraft Launcher and will create a new profile \"Honertis " + version.replace("Honertis v", "") + "\" for it.");
	}
}
