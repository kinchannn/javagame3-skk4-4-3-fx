import java.util.*;
import javafx.scene.image.Image;

/**
 * サンドマスター
 * G83 CA-SM01
 */
public class KSpriteG83 extends KSpriteG00 implements KConstant {

	/** 被弾数 */
	private		int					hidan		= 0;

	/** フェーズ */
	private		int					phase		= 0;

	/** 時間 */
	private		int					time		= 0;

	/** 砲台 */
	private		KSpriteG84			spriteG84	= null;

	/** 角度 */
	protected	int					angle		= 0;

	/** 角度（向かう角度） */
	private		int					angleNext	= -1;

	/**
	 * イメージ初期化
	 * <pre>
	 * イメージの取り込みを行います。
	 * </pre>
	 */
	public static void initImage() {

		Image imageG83_0 = null;
		Image imageG83_1 = null;
		Image imageG83_2 = null;

		imageG83_0 = KImage.getImage("image/imageG83_0.gif");
		imageG83_1 = KImage.getImage("image/imageG83_1.gif");
		imageG83_2 = KImage.getImage("image/imageG83_2.gif");

		KSpriteG83.setImage(KSpriteG83.class, new Image[]{
			imageG83_0,
			imageG83_1,
			imageG83_2
		});

	} // end initImage

	/**
	 * コンストラクタ
	 */
	public KSpriteG83(KPanel panel, double x, int c){

		super(panel);

		// 座標設定
		super.setLayoutX(x);
		super.setLayoutY(-128);

		// 角度・回転を設定
		if(c == G83_U){
			this.angle = 270;
			super.setRotate(270);
		}else if(c == G83_D){
			this.angle = 90;
			super.setRotate(90);
		}else if(c == G83_L){
			this.angle = 180;
			super.setRotate(180);
		}else if(c == G83_R){
			this.angle = 0;
			super.setRotate(0);
		}

	} // end KSpriteG83

	/**
	 * 砲台セット
	 */
	public void setSpriteG84(KSpriteG84 spriteG84){
		this.spriteG84 = spriteG84;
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

		// 破壊されている場合、
		if(isBomb()){
			// リターン
			return;
		}

		// 時間＋１
		time++;

		// 角度（向かう角度）が設定されていない場合、
		if(angleNext == -1){

			//
			// 前進
			//

			// ラジアンを計算
			double rad = angle * Math.PI / 180;

			// 移動量を計算
			double mx = Math.cos(rad) * 0.5;
			double my = Math.sin(rad) * 0.5;

			// 移動場所を取得
			double x = super.getLayoutX() + mx;
			double y = super.getLayoutY() + my;

			// イメージを変更する場合、
			if(time % 10 == 0){
				// イメージ変更
				setImage((time / 10) % 3);
			}

			// スプライト一覧取得
			List spriteLst = panel.getSpriteLst(LAYOUT_JIMEN_2);

			// スプライト一覧の件数を取得
			int countSpriteLst = spriteLst.size();

			// スプライト一覧の件数分、ループ
			for(int i = 0; i < countSpriteLst; i++){

				// スプライトを取得
				KSprite sprite = (KSprite)spriteLst.get(i);

				// 壁、ブロック、バリケードの場合、
				if(sprite instanceof KSpriteK02 || sprite instanceof KSpriteK03|| sprite instanceof KSpriteG39){

					// スプライトXY取得
					double xSpriteKabe = sprite.getLayoutX();
					double ySpriteKabe = sprite.getLayoutY();

					// 当たり判定
					if(x - sprite.getFitWidth() < xSpriteKabe && xSpriteKabe < (x + this.getWidth()) &&
						y - sprite.getFitHeight() < ySpriteKabe && ySpriteKabe < (y + this.getHeight())){

						// 角度（向かう角度）を変更
						angleNext = angle + ((Math.random() < 0.5)?-90: 90);

						// ループを抜ける
						break;

					} // end if 当たり判定

				} // end if 壁の場合

			} // end for スプライト一覧の件数分、ループ

			// 角度（向かう角度）が設定されていない場合、
			if(angleNext == -1){

				// 移動
				super.setLayoutX(x);
				super.setLayoutY(y);

			} // end if 角度（向かう角度）が設定されている場合

		// 角度（向かう角度）が設定されている場合、
		}else{

			// 加算する角度
			int mAngle = (angle < angleNext)?2: -2;

			// 角度を変更
			angle = angle + mAngle;

			// 回転を設定
			super.setRotate(angle);

			// 砲台が存在する場合、
			if(spriteG84 != null){

				// 砲台の角度を変更
				spriteG84.angle = spriteG84.angle + mAngle;

				// 砲台の回転を設定
				spriteG84.setRotate(spriteG84.angle);

			} // end if 砲台が存在する場合

			// 角度が一緒になった場合、
			if(angle == angleNext){
				// 角度（向かう角度）を初期値に戻す
				angleNext = -1;
			}

		} // end if 角度（向かう角度）が設定されている場合

		// 座標を取得
		double x = super.getLayoutX();
		double y = super.getLayoutY();

		// 画面の外に出た場合、
		if(y < - 128 || y > HEIGHT || x < -64 || x > WIDTH){
			// スプライトを消す（砲台も一緒に消す）
			this.removeSprite();
		}

	} // end run

	/**
	 * 爆発
	 */
	public void bomb(){

		// 被弾数＋１
		hidan++;

		// 被弾数が10未満の場合、
		if(hidan < 10){

			// 耐える音
			((KCtrlSKK)panel.getKCtrl()).startWaveTekiTaeru();

			// 被弾数が4の場合、
			if(hidan == 4){

				// 砲台を破壊
				this.spriteG84.bomb();

				// 砲台の参照を削除
				this.spriteG84 = null;

			} // end if

			// リターン
			return;
		}

		// 300点
		((KCtrlSKK)panel.getKCtrl()).addScore(300);

		// 地上物爆発音スタート
		((KCtrlSKK)panel.getKCtrl()).startWaveJimenBomb();

		super.bomb();

	} // end bomb

	/**
	 * スプライト削除
	 * <pre>
	 * 自スプライトを削除すると同時に、砲台も削除します。
	 * <pre>
	 */
	public void removeSprite(){

		// 自スプライトを削除
		super.removeSprite();

		// 砲台が存在する場合、
		if(spriteG84 != null){
			// 砲台を削除
			spriteG84.removeSprite();
		}

	} // end removeSprite

}
