import javafx.scene.image.Image;
import java.util.*;

/**
 * ドック
 */
public class KSpriteT54 extends KSpriteT00 implements KConstant {

	/** 被弾数 */
	private		int					hidan		= 0;

	/** スプライトグループ */
	private		KSpriteGroupT54		spriteGroup	= null;

	/** 位置 */
	private		int					pos			= 0;

	/** X座標（初期値） */
	private		double				xDefault	= 0;

	/** Y移動量 */
	private		double				my			= 2;

	/** フェーズ */
	private		int					phase		= 0;

	/** 時間 */
	private		int					time		= 0;

	/**
	 * イメージ初期化
	 * <pre>
	 * イメージの取り込みを行います。
	 * </pre>
	 */
	public static void initImage() {

		Image imageT54_U = null;
		Image imageT54_C = null;
		Image imageT54_S = null;
		Image imageT54_D = null;

		imageT54_U = KImage.getImage("image/imageT54_U.gif");
		imageT54_C = KImage.getImage("image/imageT54_C.gif");
		imageT54_S = KImage.getImage("image/imageT54_S.gif");
		imageT54_D = KImage.getImage("image/imageT54_D.gif");

		KSpriteT54.setImage(KSpriteT54.class, new Image[]{
			imageT54_U,
			imageT54_C,
			imageT54_S,
			imageT54_D
		});

	} // end initImage

	/**
	 * コンストラクタ
	 * @param panel KPanel
	 * @param spriteGroup KSpriteGroupT54
	 * @param pos 位置
	 * @param strPlace 方向 "R"−右 ／ "L"−左
	 */
	public KSpriteT54(KPanel panel, KSpriteGroupT54 spriteGroup, int pos, String strPlace){

		super(panel);

		// スプライトグループを保持
		this.spriteGroup = spriteGroup;

		// 位置を保持
		this.pos = pos;

		// X位置決定
		xDefault = ("L".equals(strPlace))?16: 584;

		// 方向が設定されている場合、
		if(strPlace != null){

			// 反対の場合、
			if("R".equals(strPlace)){

				// 座標を設定
				xDefault = xDefault - super.getWidth();
				super.setLayoutX(xDefault);

				// ひっくり返す
				super.setScaleX(-1);

			}

		} // end if

		super.setLayoutY(-336);

		// 時間を初期化
		time = 0;

		// ドック上の場合、
		if(pos == KSpriteGroupT54.UP){

			// イメージを設定
			setImage(0);

			// 座標を設定
			super.setLayoutX(xDefault);

		// ドック中の場合、
		}else if(pos == KSpriteGroupT54.CENTER){

			// イメージを設定
			setImage(1);

			// 座標を設定
			super.setLayoutX(xDefault);
			super.setLayoutY(-176);

			// 方向が設定されている場合、
			if(strPlace != null){

				// 右の場合、
				if("R".equals(strPlace)){

					// 座標を設定
					xDefault = xDefault + 216;
					super.setLayoutX(xDefault);

				}

			} // end if

		// ドック横の場合、
		}else if(pos == KSpriteGroupT54.SIDE){

			// イメージを設定
			setImage(2);

			// 座標を設定
			xDefault = xDefault + 48;
			super.setLayoutX(xDefault);
			super.setLayoutY(-192);

			// 方向が設定されている場合、
			if(strPlace != null){

				// 右の場合、
				if("R".equals(strPlace)){

					// 座標を設定
					xDefault = xDefault - 32;
					super.setLayoutX(xDefault);

				}

			} // end if

		// ドック下の場合、
		}else if(pos == KSpriteGroupT54.DOWN){

			// イメージを設定
			setImage(3);

			// 座標を設定
			super.setLayoutX(xDefault);
			super.setLayoutY(-112);

			// 方向が設定されている場合、
			if(strPlace != null){

				// 右の場合、
				if("R".equals(strPlace)){

					// 座標を設定
					xDefault = xDefault + 216;
					super.setLayoutX(xDefault);

				}

			} // end if

		}

		// サイズ設定
		super.setFitWidth(this.getWidthNow());
		super.setFitHeight(this.getHeightNow());

	} // end KSpriteT54

	/**
	 * 実行
	 * <pre>
	 * 当オブジェクトのふるまいを決定します。
	 * <pre>
	 */
	public void run(){

		// 親クラスを実行する
		super.run();

		// 撃墜している場合、
		if(isBomb()){
			// リターン
			return;
		}

		// XY座標取得
		double x = super.getLayoutX();
		double y = super.getLayoutY();

		// 移動
		y = y + this.my;

		// 画面の外に出た場合、
		if(y > HEIGHT){
			// スプライトを消す
			super.removeSprite();
		}

		// Y座標設定
		super.setLayoutY(y);

		// ドック上 または ドック横 の場合、
		if(pos == KSpriteGroupT54.UP || pos == KSpriteGroupT54.SIDE){

			// フェーズが1の場合、
			if(phase == 1){

				// 時間＋１
				time++;

				// 0.5秒
				if(time >= 30){

					// フェーズを2へ
					phase = 2;

					// 時間を初期化
					time = 0;

				}

			// フェーズが2の場合、
			}else if(phase == 2){

				// 時間＋１
				time++;

				// ブルブル揺らす
				super.setLayoutX(xDefault + (time % 8) / 2);

				// 1.0秒
				if(time >= 60){

					// フェーズを3へ
					phase = 3;

					// 時間を初期化
					time = 0;

					// ドック上 の場合、
					if(pos == KSpriteGroupT54.UP || pos == KSpriteGroupT54.SIDE){

						// スプライトを一旦、削除
						this.removeSprite();

						// スプライトを追加。地面の層に移動
						super.getKPanel().addSprite(LAYOUT_JIMEN_1, this);

					}

				}

			// フェーズが3の場合
			}else if(phase == 3){

				// 時間＋１
				time++;

				// 相対的な大きさを計算
				double hiritu = (240d - time) / 240;

				// サイズ設定
				super.setFitWidth(this.getWidthNow() * hiritu);
				super.setFitHeight(this.getHeightNow() * hiritu);

				// ドック上の場合、
				if(pos == KSpriteGroupT54.UP){

					// 座標を補正
					super.setLayoutX(xDefault + time / 2);

				// ドック横の場合、
				}else if(pos == KSpriteGroupT54.SIDE){

					// 座標を補正
					super.setLayoutX(xDefault + time / 2.8d);
					super.setLayoutY(super.getLayoutY() - ((time % 2 == 0)?1: 0));

				}

				// 1.5秒
				if(time >= 90){

					// フェーズを4へ
					phase = 4;

					// 時間を初期化
					time = 0;

				}

			// フェーズが4の場合
			}else if(phase == 4){

				// 爆発
				// 自クラスではなく、スーパークラスの爆発を呼び出す
				super.bomb();

			} // end if フェーズが3の場合

		} // end if ドック上 または ドック横 の場合

		//
		// 自機当たり判定
		//

		// ドック中 または ドック横 の場合、
		// または ドック上でフェーズが3の場合、
		if(pos == KSpriteGroupT54.CENTER || pos == KSpriteGroupT54.SIDE ||
						pos == KSpriteGroupT54.UP && phase == 3){

			// 自機を取得
			KSpriteShip spriteShip = ((KCtrlSKK)panel.getKCtrl()).getSpriteShip();

			// 自機XY取得
			double xSpriteShip = spriteShip.getLayoutX();
			double ySpriteShip = spriteShip.getLayoutY();

			// 大きさ取得
			double widthSpriteShip = spriteShip.getFitWidth();
			double heightSpriteShip = spriteShip.getFitHeight();

			// 当たり判定
			if(x + 16 < (xSpriteShip + widthSpriteShip) && xSpriteShip < (x + this.getFitWidth() - 16) &&
							y + 16 < (ySpriteShip + heightSpriteShip) && ySpriteShip < (y + this.getFitHeight() - 16)){

				// 被弾中以外の場合、
				if(!spriteShip.isHidan()){

					// 被弾処理
					spriteShip.hidan();

				}

			} // end if 当たり判定

		} // end if 当たり判定が必要な場合

	} // end run

	/**
	 * 当たり判定
	 * @return true：する ／ false：しない
	 */
	public boolean isHanteiAtari(){

		// ドック上の場合、
		if(pos == KSpriteGroupT54.UP){

			// フェーズが3の場合、
			if(phase == 3){

				// 当たり判定をする
				return true;

			// フェーズが2以外の場合、
			}else{

				// 当たり判定をしない
				return false;

			}

		// ドック中の場合、
		}else if(pos == KSpriteGroupT54.CENTER){

			// 当たり判定をする
			return true;

		// ドック横の場合、
		}else if(pos == KSpriteGroupT54.SIDE){

			// 当たり判定をする
			return true;

		// ドック下の場合、
		}else{

			// 当たり判定をしない
			return false;

		} // end if

	} // end isHanteiAtari

	/**
	 * 爆発
	 */
	public void bomb(){

		// 被弾数＋１
		hidan++;

		// ドック中の場合、
		if(pos == KSpriteGroupT54.CENTER){

			// 被弾数が16未満の場合、
			if(hidan < 16){

				// 耐える音
				((KCtrlSKK)panel.getKCtrl()).startWaveTekiTaeru();

				// リターン
				return;
			}

			// 800点
			((KCtrlSKK)panel.getKCtrl()).addScore(800);

			super.bomb();

			// スプライトグループに削除を通知
			spriteGroup.removeSprite();

		// ドック横の場合、
		}else if(pos == KSpriteGroupT54.SIDE){

			// 被弾数が60未満の場合、
			if(hidan < 60){

				// 耐える音
				((KCtrlSKK)panel.getKCtrl()).startWaveTekiTaeru();

				// リターン
				return;
			}

			// 5000点
			((KCtrlSKK)panel.getKCtrl()).addScore(5000);

			super.bomb();

		} // end if ドック横の場合

	} // end bomb

	/**
	 * 落下
	 */
	public void fall(){

		// フェーズを1へ
		phase = 1;

	} // end fall

	/**
	 * Y移動量設定
	 * <pre>
	 * Y移動量を設定します。
	 * <pre>
	 * @param my Y移動量
	 */
	public void setMY(double my){
		this.my = my;
	}

}
