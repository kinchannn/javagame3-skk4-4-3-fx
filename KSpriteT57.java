import javafx.scene.image.Image;
import java.util.*;

/**
 * 敵５７ ハッチ／艦橋／CPU
 */
public class KSpriteT57 extends KSpriteT00 implements KConstant {

	/** 被弾数 */
	private		int					hidan		= 0;

	/**
	 * イメージ初期化
	 * <pre>
	 * イメージの取り込みを行います。
	 * </pre>
	 */
	public static void initImage() {

		Image imageT57_0 = null;
		Image imageT57_1 = null;
		Image imageT57_2 = null;
		Image imageT57_3 = null;

		imageT57_0 = KImage.getImage("image/imageT57_0.gif");
		imageT57_1 = KImage.getImage("image/imageT57_1.gif");
		imageT57_2 = KImage.getImage("image/imageT57_2.gif");
		imageT57_3 = KImage.getImage("image/imageT57_3.gif");

		KSpriteT57.setImage(KSpriteT57.class, new Image[]{
			imageT57_0,
			imageT57_1,
			imageT57_2,
			imageT57_3
		});

	} // end initImage

	/**
	 * コンストラクタ
	 */
	public KSpriteT57(KPanel panel, int image){

		super(panel);

		// イメージ設定
		super.setImage(image);

		// 艦橋の場合、
		if(image == 1){
			// 高さを変更
			super.setFitHeight(256);
		}

	} // end KSpriteT57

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

	/**
	 * 爆発
	 */
	public void bomb(){

		// 被弾数＋１
		hidan++;

		// 被弾数が32未満の場合、
		if(hidan < 32){

			// 耐える音
			((KCtrlSKK)panel.getKCtrl()).startWaveTekiTaeru();

			// リターン
			return;
		}

		// 3000点
		((KCtrlSKK)panel.getKCtrl()).addScore(3000);

		super.bomb();

	} // end bomb

}
