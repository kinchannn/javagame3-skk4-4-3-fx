import java.util.*;
import javafx.scene.image.Image;

/**
 * 洞窟０１−地面
 * <pre>
 * 32ドットのいろいろな地面を扱います。
 * 静的な一般的な地面です。
 * <pre>
 */
public class KSpriteK01 extends KSpriteJ00 implements KConstant {

	/**
	 * イメージ初期化
	 * <pre>
	 * イメージの取り込みを行います。
	 * </pre>
	 */
	public static void initImage() {

		Image imageK01_00 = null;
		Image imageK01_01 = null;
		Image imageK01_02 = null;
		Image imageK01_03 = null;
		Image imageK01_04 = null;
		Image imageK01_05 = null;
		Image imageK01_06 = null;
		Image imageK01_07 = null;
		Image imageK01_08 = null;
		Image imageK01_10 = null;
		Image imageK01_11 = null;
		Image imageK01_12 = null;
		Image imageK01_13 = null;
		Image imageK01_14 = null;
		Image imageK01_15 = null;
		Image imageK01_16 = null;
		Image imageK01_17 = null;
		Image imageK01_18 = null;
		Image imageK01_19 = null;
		Image imageK01_20 = null;
		Image imageK01_21 = null;
		Image imageK01_22 = null;
		Image imageK01_23 = null;
		Image imageK01_24 = null;
		Image imageK01_25 = null;
		Image imageK01_26 = null;

		imageK01_00 = KImage.getImage("image/imageK01_00.gif");
		imageK01_01 = KImage.getImage("image/imageK01_01.gif");
		imageK01_02 = KImage.getImage("image/imageK01_02.gif");
		imageK01_03 = KImage.getImage("image/imageK01_03.gif");
		imageK01_04 = KImage.getImage("image/imageK01_04.gif");
		imageK01_05 = KImage.getImage("image/imageK01_05.gif");
		imageK01_06 = KImage.getImage("image/imageK01_06.gif");
		imageK01_07 = KImage.getImage("image/imageK01_07.gif");
		imageK01_08 = KImage.getImage("image/imageK01_08.gif");
		imageK01_10 = KImage.getImage("image/imageJ01_00.gif");
		imageK01_11 = KImage.getImage("image/imageJ01_01.gif");
		imageK01_12 = KImage.getImage("image/imageJ01_02.gif");
		imageK01_13 = KImage.getImage("image/imageJ01_03.gif");
		imageK01_14 = KImage.getImage("image/imageJ01_04.gif");
		imageK01_15 = KImage.getImage("image/imageJ01_05.gif");
		imageK01_16 = KImage.getImage("image/imageJ01_06.gif");
		imageK01_17 = KImage.getImage("image/imageK01_17.gif");
		imageK01_18 = KImage.getImage("image/imageK01_18.gif");
		imageK01_19 = KImage.getImage("image/imageK01_19.gif");
		imageK01_20 = KImage.getImage("image/imageK01_20.gif");
		imageK01_21 = KImage.getImage("image/imageK01_21.gif");
		imageK01_22 = KImage.getImage("image/imageK01_22.gif");
		imageK01_23 = KImage.getImage("image/imageK01_23.gif");
		imageK01_24 = KImage.getImage("image/imageK01_24.gif");
		imageK01_25 = KImage.getImage("image/imageK01_25.gif");
		imageK01_26 = KImage.getImage("image/imageK01_26.gif");

		KSpriteK01.setImage(KSpriteK01.class, new Image[]{
			imageK01_00,
			imageK01_01,
			imageK01_02,
			imageK01_03,
			imageK01_04,
			imageK01_05,
			imageK01_06,
			imageK01_07,
			imageK01_08,
			imageK01_10,
			imageK01_11,
			imageK01_12,
			imageK01_13,
			imageK01_14,
			imageK01_15,
			imageK01_16,
			imageK01_17,
			imageK01_18,
			imageK01_19,
			imageK01_20,
			imageK01_21,
			imageK01_22,
			imageK01_23,
			imageK01_24,
			imageK01_25,
			imageK01_26
		});

	} // end initImage

	/**
	 * コンストラクタ
	 */
	public KSpriteK01(KPanel panel, double x, int image){

		super(panel);

		int tekiImage = -1;

		tekiImage = (image == K01_00)?  0: tekiImage;
		tekiImage = (image == K01_01)?  1: tekiImage;
		tekiImage = (image == K01_02)?  2: tekiImage;
		tekiImage = (image == K01_03)?  3: tekiImage;
		tekiImage = (image == K01_04)?  4: tekiImage;
		tekiImage = (image == K01_05)?  5: tekiImage;
		tekiImage = (image == K01_06)?  6: tekiImage;
		tekiImage = (image == K01_07)?  7: tekiImage;
		tekiImage = (image == K01_08)?  8: tekiImage;
		tekiImage = (image == K01_10)?  9: tekiImage;
		tekiImage = (image == K01_11)? 10: tekiImage;
		tekiImage = (image == K01_12)? 11: tekiImage;
		tekiImage = (image == K01_13)? 12: tekiImage;
		tekiImage = (image == K01_14)? 13: tekiImage;
		tekiImage = (image == K01_15)? 14: tekiImage;
		tekiImage = (image == K01_16)? 15: tekiImage;
		tekiImage = (image == K01_17)? 16: tekiImage;
		tekiImage = (image == K01_18)? 17: tekiImage;
		tekiImage = (image == K01_19)? 18: tekiImage;
		tekiImage = (image == K01_20)? 19: tekiImage;
		tekiImage = (image == K01_21)? 20: tekiImage;
		tekiImage = (image == K01_22)? 21: tekiImage;
		tekiImage = (image == K01_23)? 22: tekiImage;
		tekiImage = (image == K01_24)? 23: tekiImage;
		tekiImage = (image == K01_25)? 24: tekiImage;
		tekiImage = (image == K01_26)? 25: tekiImage;

		setImage(tekiImage);

		super.setLayoutX(x);
		super.setLayoutY(-128);

	} // end KSpriteK01

	/**
	 * 実行
	 * <pre>
	 * 当オブジェクトのふるまいを決定します。
	 * 継承先で定義をしてください。
	 * <pre>
	 */
	public void run(){

		// スーパークラスを呼び出す
		// 移動はスーパークラスで制御
		super.run();

	}

}
