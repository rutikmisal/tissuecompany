package com.tissue.tissuecompany;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

@SpringBootApplication
public class TissuecompanyApplication {

	public static void main(String[] args) {
		try {
			File targetDir = new File("src/main/resources/static/images");
			if (!targetDir.exists()) {
				targetDir.mkdirs();
			}
			
			String brainPath = "C:\\Users\\DELL\\.gemini\\antigravity\\brain\\874bbc06-6d13-4b0c-9871-c7255ad738ea\\";
			String[] sources = { "media__1778993882607.jpg", "media__1778993882795.jpg", "media__1778993882965.jpg", "media__1778994731949.png" };
			String[] targets = { "visiting-card.jpg", "poster.jpg", "packaging.jpg", "logo.png" };
			
			for (int i = 0; i < sources.length; i++) {
				File src = new File(brainPath + sources[i]);
				if (src.exists()) {
					File dest = new File(targetDir, targets[i]);
					Files.copy(src.toPath(), dest.toPath(), StandardCopyOption.REPLACE_EXISTING);
					
					File classesDir = new File("target/classes/static/images");
					if (!classesDir.exists()) {
						classesDir.mkdirs();
					}
					Files.copy(src.toPath(), new File(classesDir, targets[i]).toPath(), StandardCopyOption.REPLACE_EXISTING);
				}
			}

			// Copy new premium catalog images
			String catalogBrainPath = "C:\\Users\\DELL\\.gemini\\antigravity\\brain\\ac945295-461d-4de5-9c2c-9689509d66ef\\";
			String[] catalogSources = {
				"media__1778995969579.jpg",
				"media__1778995976316.jpg",
				"media__1778995983131.jpg",
				"media__1778995994318.jpg",
				"media__1778996017000.jpg"
			};
			String[] catalogTargets = {
				"facial-tissue.jpg",
				"kitchen-roll.jpg",
				"toilet-roll.jpg",
				"table-napkins.jpg",
				"jumbo-roll.jpg"
			};
			
			for (int i = 0; i < catalogSources.length; i++) {
				File src = new File(catalogBrainPath + catalogSources[i]);
				if (src.exists()) {
					File dest = new File(targetDir, catalogTargets[i]);
					Files.copy(src.toPath(), dest.toPath(), StandardCopyOption.REPLACE_EXISTING);
					
					File classesDir = new File("target/classes/static/images");
					if (!classesDir.exists()) {
						classesDir.mkdirs();
					}
					Files.copy(src.toPath(), new File(classesDir, catalogTargets[i]).toPath(), StandardCopyOption.REPLACE_EXISTING);
				}
			}

			// Copy Premium Soft Napkin (24 x 24) image
			try {
				String newBrainPath = "C:\\Users\\DELL\\.gemini\\antigravity\\brain\\b8056093-ece2-4b96-9e07-17e18fc9afe7\\";
				File src = new File(newBrainPath + "media__1779172891002.jpg");
				if (src.exists()) {
					File dest = new File(targetDir, "napkin-24x24.jpg");
					Files.copy(src.toPath(), dest.toPath(), StandardCopyOption.REPLACE_EXISTING);
					
					File classesDir = new File("target/classes/static/images");
					if (!classesDir.exists()) {
						classesDir.mkdirs();
					}
					Files.copy(src.toPath(), new File(classesDir, "napkin-24x24.jpg").toPath(), StandardCopyOption.REPLACE_EXISTING);
					System.out.println("RM PREMIUM INFO: Copied napkin-24x24.jpg successfully!");
				}
			} catch (Exception e) {
				System.err.println("Error copying napkin-24x24 image: " + e.getMessage());
			}

			// Copy Soft Standard Toilet Roll image
			try {
				String newBrainPath = "C:\\Users\\DELL\\.gemini\\antigravity\\brain\\b8056093-ece2-4b96-9e07-17e18fc9afe7\\";
				File src = new File(newBrainPath + "toilet_roll_mockup_1779173522533.png");
				if (src.exists()) {
					File dest = new File(targetDir, "toilet-roll-premium.png");
					Files.copy(src.toPath(), dest.toPath(), StandardCopyOption.REPLACE_EXISTING);
					
					File classesDir = new File("target/classes/static/images");
					if (!classesDir.exists()) {
						classesDir.mkdirs();
					}
					Files.copy(src.toPath(), new File(classesDir, "toilet-roll-premium.png").toPath(), StandardCopyOption.REPLACE_EXISTING);
					System.out.println("RM PREMIUM INFO: Copied toilet-roll-premium.png successfully!");
				}
			} catch (Exception e) {
				System.err.println("Error copying toilet roll image: " + e.getMessage());
			}

			// Copy Restaurant Table Napkins image
			try {
				String newBrainPath = "C:\\Users\\DELL\\.gemini\\antigravity\\brain\\b8056093-ece2-4b96-9e07-17e18fc9afe7\\";
				File src = new File(newBrainPath + "media__1779173623995.jpg");
				if (src.exists()) {
					File dest = new File(targetDir, "restaurant-napkins.jpg");
					Files.copy(src.toPath(), dest.toPath(), StandardCopyOption.REPLACE_EXISTING);
					
					File classesDir = new File("target/classes/static/images");
					if (!classesDir.exists()) {
						classesDir.mkdirs();
					}
					Files.copy(src.toPath(), new File(classesDir, "restaurant-napkins.jpg").toPath(), StandardCopyOption.REPLACE_EXISTING);
					System.out.println("RM PREMIUM INFO: Copied restaurant-napkins.jpg successfully!");
				}
			} catch (Exception e) {
				System.err.println("Error copying restaurant napkins image: " + e.getMessage());
			}

			// Copy Ultra Absorbent Kitchen Tissue Roll image
			try {
				String newBrainPath = "C:\\Users\\DELL\\.gemini\\antigravity\\brain\\b8056093-ece2-4b96-9e07-17e18fc9afe7\\";
				File src = new File(newBrainPath + "media__1779173849583.jpg");
				if (src.exists()) {
					File dest = new File(targetDir, "kitchen-roll.jpg");
					Files.copy(src.toPath(), dest.toPath(), StandardCopyOption.REPLACE_EXISTING);
					
					File classesDir = new File("target/classes/static/images");
					if (!classesDir.exists()) {
						classesDir.mkdirs();
					}
					Files.copy(src.toPath(), new File(classesDir, "kitchen-roll.jpg").toPath(), StandardCopyOption.REPLACE_EXISTING);
					System.out.println("RM PREMIUM INFO: Copied kitchen-roll.jpg successfully!");
				}
			} catch (Exception e) {
				System.err.println("Error copying kitchen roll image: " + e.getMessage());
			}

			// Copy Heavy Duty Industrial Wipes image
			try {
				String newBrainPath = "C:\\Users\\DELL\\.gemini\\antigravity\\brain\\b8056093-ece2-4b96-9e07-17e18fc9afe7\\";
				File src = new File(newBrainPath + "media__1779176048540.jpg");
				if (src.exists()) {
					File dest = new File(targetDir, "industrial-wipes.jpg");
					Files.copy(src.toPath(), dest.toPath(), StandardCopyOption.REPLACE_EXISTING);
					
					File classesDir = new File("target/classes/static/images");
					if (!classesDir.exists()) {
						classesDir.mkdirs();
					}
					Files.copy(src.toPath(), new File(classesDir, "industrial-wipes.jpg").toPath(), StandardCopyOption.REPLACE_EXISTING);
					System.out.println("RM PREMIUM INFO: Copied industrial-wipes.jpg successfully!");
				}
			} catch (Exception e) {
				System.err.println("Error copying industrial wipes image: " + e.getMessage());
			}

			// Copy Premium Facial Tissue Paper image
			try {
				String newBrainPath = "C:\\Users\\DELL\\.gemini\\antigravity\\brain\\b8056093-ece2-4b96-9e07-17e18fc9afe7\\";
				File src = new File(newBrainPath + "media__1779176308351.jpg");
				if (src.exists()) {
					File dest = new File(targetDir, "facial-tissue.jpg");
					Files.copy(src.toPath(), dest.toPath(), StandardCopyOption.REPLACE_EXISTING);
					
					File classesDir = new File("target/classes/static/images");
					if (!classesDir.exists()) {
						classesDir.mkdirs();
					}
					Files.copy(src.toPath(), new File(classesDir, "facial-tissue.jpg").toPath(), StandardCopyOption.REPLACE_EXISTING);
					System.out.println("RM PREMIUM INFO: Copied facial-tissue.jpg successfully!");
				}
			} catch (Exception e) {
				System.err.println("Error copying facial tissue image: " + e.getMessage());
			}

			// Copy Commercial Jumbo Roll image
			try {
				String newBrainPath = "C:\\Users\\DELL\\.gemini\\antigravity\\brain\\b8056093-ece2-4b96-9e07-17e18fc9afe7\\";
				File src = new File(newBrainPath + "media__1779176454497.jpg");
				if (src.exists()) {
					File dest = new File(targetDir, "jumbo-roll.jpg");
					Files.copy(src.toPath(), dest.toPath(), StandardCopyOption.REPLACE_EXISTING);
					
					File classesDir = new File("target/classes/static/images");
					if (!classesDir.exists()) {
						classesDir.mkdirs();
					}
					Files.copy(src.toPath(), new File(classesDir, "jumbo-roll.jpg").toPath(), StandardCopyOption.REPLACE_EXISTING);
					System.out.println("RM PREMIUM INFO: Copied jumbo-roll.jpg successfully!");
				}
			} catch (Exception e) {
				System.err.println("Error copying jumbo roll image: " + e.getMessage());
			}

			// Copy Premium Soft Napkin (14 x 14) image
			try {
				String newBrainPath = "C:\\Users\\DELL\\.gemini\\antigravity\\brain\\b8056093-ece2-4b96-9e07-17e18fc9afe7\\";
				File src = new File(newBrainPath + "media__1779177607217.jpg");
				if (src.exists()) {
					File dest = new File(targetDir, "napkin-14x14.jpg");
					Files.copy(src.toPath(), dest.toPath(), StandardCopyOption.REPLACE_EXISTING);
					
					File classesDir = new File("target/classes/static/images");
					if (!classesDir.exists()) {
						classesDir.mkdirs();
					}
					Files.copy(src.toPath(), new File(classesDir, "napkin-14x14.jpg").toPath(), StandardCopyOption.REPLACE_EXISTING);
					System.out.println("RM PREMIUM INFO: Copied napkin-14x14.jpg successfully!");
				}
			} catch (Exception e) {
				System.err.println("Error copying napkin-14x14 image: " + e.getMessage());
			}

			// Copy Premium Soft Napkin (20 x 20) image
			try {
				String newBrainPath = "C:\\Users\\DELL\\.gemini\\antigravity\\brain\\b8056093-ece2-4b96-9e07-17e18fc9afe7\\";
				File src = new File(newBrainPath + "media__1779178701901.jpg");
				if (src.exists()) {
					File dest = new File(targetDir, "napkin-20x20.jpg");
					Files.copy(src.toPath(), dest.toPath(), StandardCopyOption.REPLACE_EXISTING);
					
					File classesDir = new File("target/classes/static/images");
					if (!classesDir.exists()) {
						classesDir.mkdirs();
					}
					Files.copy(src.toPath(), new File(classesDir, "napkin-20x20.jpg").toPath(), StandardCopyOption.REPLACE_EXISTING);
					System.out.println("RM PREMIUM INFO: Copied napkin-20x20.jpg successfully!");
				}
			} catch (Exception e) {
				System.err.println("Error copying napkin-20x20 image: " + e.getMessage());
			}

			// Copy Custom Logo Printed Napkins image
			try {
				String newBrainPath = "C:\\Users\\DELL\\.gemini\\antigravity\\brain\\b8056093-ece2-4b96-9e07-17e18fc9afe7\\";
				File src = new File(newBrainPath + "media__1779179337253.jpg");
				if (src.exists()) {
					File dest = new File(targetDir, "custom-logo-napkins.jpg");
					Files.copy(src.toPath(), dest.toPath(), StandardCopyOption.REPLACE_EXISTING);
					
					File classesDir = new File("target/classes/static/images");
					if (!classesDir.exists()) {
						classesDir.mkdirs();
					}
					Files.copy(src.toPath(), new File(classesDir, "custom-logo-napkins.jpg").toPath(), StandardCopyOption.REPLACE_EXISTING);
					System.out.println("RM PREMIUM INFO: Copied custom-logo-napkins.jpg successfully!");
				}
			} catch (Exception e) {
				System.err.println("Error copying custom logo printed napkins image: " + e.getMessage());
			}
		} catch (Exception e) {
			System.err.println("Error copying assets: " + e.getMessage());
		}
		SpringApplication.run(TissuecompanyApplication.class, args);
	}

}
