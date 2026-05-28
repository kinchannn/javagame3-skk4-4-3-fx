import javafx.scene.image.Image;
import java.util.*;

/**
 * 敵５１ KK-0711-51 旧型戦艦 ゴル （ゴル級）
 */
public class KSpriteT51 extends KSpriteT00 implements KConstant {

	/**
	 * イメージ初期化
	 * <pre>
	 * イメージの取り込みを行います。
	 * </pre>
	 */
	public static void initImage() {

		Image imageT51 = null;

		imageT51 = KImage.getImage("image/imageT51.gif");

		KSpriteT51.setImage(KSpriteT51.class, imageT51);

	} // end initImage

	/**
	 * コンストラクタ
	 */
	public KSpriteT51(KPanel panel, KSpriteGroupT51 spriteGroup){

		super(panel);

	} // end KSpriteT51

	/**
	 * 実行
	 * <pre>
	 * 当オブジェクトのふるまいを決定します。
	 * 継承先で定義をしてください。
	 * <pre>
	 */
	public void run(){

		super.run();

	} // end run

}
