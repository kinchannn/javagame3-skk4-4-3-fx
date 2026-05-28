import javafx.scene.image.Image;
import java.util.*;

/**
 * 地面Ｘ０２ 32ドット
 */
public class KSpriteX02 extends KSpriteJ00 implements KConstant {

	private			int			pat			= 0;

	/**
	 * イメージ初期化
	 * <pre>
	 * イメージの取り込みを行います。
	 * </pre>
	 */
	public static void initImage() {

		Image imageX02_00 = null;
		Image imageX02_01 = null;

		imageX02_00 = KImage.getImage("image/imageX02_00.gif");
		imageX02_01 = KImage.getImage("image/imageX02_01.gif");

		KSpriteX02.setImage(KSpriteX02.class, new Image[]{
			imageX02_00,
			imageX02_01
		});

	} // end initImage

	/**
	 * コンストラクタ
	 */
	public KSpriteX02(KPanel panel, double x){

		super(panel);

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

		// だが、スピードが足りないため、ここで加速
		super.setLayoutY(super.getLayoutY() + 1);

	} // end run

}
