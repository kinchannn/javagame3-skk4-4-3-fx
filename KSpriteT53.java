import javafx.scene.image.Image;
import java.util.*;

/**
 * 速射砲−戦艦
 */
public class KSpriteT53 extends KSpriteT00 implements KConstant {

	/** 被弾数 */
	private		int					hidan		= 0;

	/** スプライトグループ */
	private		KSpriteGroupT51		spriteGroup	= null;

	/** 時間 */
	private		int					time		= 0;

	/**
	 * イメージ初期化
	 * <pre>
	 * イメージの取り込みを行います。
	 * </pre>
	 */
	public static void initImage() {

		Image imageT53 = null;

		imageT53 = KImage.getImage("image/imageT53.gif");

		KSpriteT53.setImage(KSpriteT53.class, imageT53);

	} // end initImage

	/**
	 * コンストラクタ
	 */
	public KSpriteT53(KPanel panel, KSpriteGroupT51 spriteGroup){

		super(panel);

		// スプライトグループを保持
		this.spriteGroup = spriteGroup;

		// 時間を初期化
		time = -300;

	} // end KSpriteT53

	/**
	 * 実行
	 * <pre>
	 * 当オブジェクトのふるまいを決定します。
	 * 継承先で定義をしてください。
	 * <pre>
	 */
	public void run(){

		// 親クラスを実行する
		super.run();

		// 時間＋１
		time++;

		// 撃墜している場合、
		if(isBomb()){
			// リターン
			return;
		}

		// ビーム発射タイミングの場合、
		if(time > 240 && time % 3 == 0){

			// ビームを生成
			KSpriteT99 spriteT99 = new KSpriteT99(super.getKPanel(), this, 6);

			// スプライト層に追加
			super.getKPanel().addSprite(LAYOUT_TEKI, spriteT99);

		}

		// 発射が終わったら、
		if(time > 270){
			// 時間を元に戻す
			time = 0;
		}

	} // end run

	/**
	 * 爆発
	 */
	public void bomb(){

		// 被弾数＋１
		hidan++;

		// 被弾数が30未満の場合、
		if(hidan < 30){

			// 耐える音
			((KCtrlSKK)panel.getKCtrl()).startWaveTekiTaeru();

			// リターン
			return;
		}

		// 500点
		((KCtrlSKK)panel.getKCtrl()).addScore(500);

		super.bomb();

		// スプライトグループに削除を通知
		spriteGroup.removeSprite();

	} // end bomb

}
