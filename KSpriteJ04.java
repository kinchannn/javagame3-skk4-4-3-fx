import javafx.scene.image.Image;
import java.util.*;

/**
 * 地面０４ 64ドット
 */
public class KSpriteJ04 extends KSpriteJ00 implements KConstant {

	/**
	 * イメージ初期化
	 * <pre>
	 * イメージの取り込みを行います。
	 * </pre>
	 */
	public static void initImage() {

		Image imageJ04_00 = null;
		Image imageJ04_01 = null;
		Image imageJ04_02 = null;
		Image imageJ04_03 = null;

		imageJ04_00 = KImage.getImage("image/imageJ04_00.gif");
		imageJ04_01 = KImage.getImage("image/imageJ04_01.gif");
		imageJ04_02 = KImage.getImage("image/imageJ04_02.gif");
		imageJ04_03 = KImage.getImage("image/imageJ04_03.gif");

		KSpriteJ04.setImage(KSpriteJ04.class, new Image[]{
			imageJ04_00,
			imageJ04_01,
			imageJ04_02,
			imageJ04_03
		});

	} // end initImage

	/**
	 * コンストラクタ
	 * @param panel KPanel
	 * @param x X座標
	 */
	public KSpriteJ04(KPanel panel, double x){

		super(panel);

		super.setLayoutX(x);
		super.setLayoutY(-128);

		// Y移動量を設定
		super.setMY(8.0);

	}

	/**
	 * コンストラクタ
	 * @param panel KPanel
	 * @param x X座標
	 * @param image イメージ
	 */
	public KSpriteJ04(KPanel panel, double x, int image){

		super(panel);

		int tekiImage = -1;

		tekiImage = (image == J04_00)?  0: tekiImage;
		tekiImage = (image == J04_01)?  1: tekiImage;
		tekiImage = (image == J04_02)?  2: tekiImage;
		tekiImage = (image == J04_03)?  3: tekiImage;

		setImage(tekiImage);

		super.setLayoutX(x);
		super.setLayoutY(-128);

	}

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

	} // end run

}
