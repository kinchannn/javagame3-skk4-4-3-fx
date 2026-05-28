import javafx.scene.image.Image;
import java.util.*;

/**
 * 架線
 */
public class KSpriteT55 extends KSpriteT00 implements KConstant {

	/** 被弾数 */
	private		int					hidan		= 0;

	/** スプライトグループ */
	private		KSpriteGroupT55		spriteGroup	= null;

	/** 位置 */
	private		int					pos			= 0;
	private		String				strLR		= null;

	/** X座標（初期値） */
	private		double				xDefault	= 0;

	/** X座標（現在） */
	private		double				xNow		= 0;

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

		Image imageT55_U = null;
		Image imageT55_C = null;
		Image imageT55_S = null;
		Image imageT55_D = null;

		imageT55_U = KImage.getImage("image/imageT55_U.gif");
		imageT55_C = KImage.getImage("image/imageT55_C.gif");
		imageT55_S = KImage.getImage("image/imageT55_S.gif");
		imageT55_D = KImage.getImage("image/imageT55_D.gif");

		KSpriteT55.setImage(KSpriteT55.class, new Image[]{
			imageT55_U,
			imageT55_C,
			imageT55_S,
			imageT55_D
		});

	} // end initImage

	/**
	 * コンストラクタ
	 * @param panel KPanel
	 * @param spriteGroup KSpriteGroupT55
	 * @param pos 位置
	 * @param strPlace 方向 "R"−右 ／ "L"−左
	 */
	public KSpriteT55(KPanel panel, KSpriteGroupT55 spriteGroup, int pos, String strPlace){

		super(panel);

		// スプライトグループを保持
		this.spriteGroup = spriteGroup;

		// 位置を保持
		this.pos = pos;
		this.strLR = strPlace;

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

		// 架線上の場合、
		if(pos == KSpriteGroupT55.UP){

			// イメージを設定
			setImage(0);

			// 座標を設定
			super.setLayoutX(xDefault);

		// 架線中の場合、
		}else if(pos == KSpriteGroupT55.CENTER){

			// イメージを設定
			setImage(1);

			// 座標を設定
			super.setLayoutX(xDefault);
			super.setLayoutY(-215);

			// 方向が設定されている場合、
			if(strPlace != null){

				// 右の場合、
				if("R".equals(strPlace)){

					// 座標を設定
					xDefault = xDefault + 226;
					super.setLayoutX(xDefault);

				}

			} // end if

		// 架線横の場合、
		}else if(pos == KSpriteGroupT55.SIDE){

			// イメージを設定
			setImage(2);

			// 座標を設定
			xDefault = xDefault + 80;
			super.setLayoutX(xDefault);
			super.setLayoutY(-288);

			// 方向が設定されている場合、
			if(strPlace != null){

				// 右の場合、
				if("R".equals(strPlace)){

					// 座標を設定
					xDefault = xDefault - 64;
					super.setLayoutX(xDefault);

				}

			} // end if

		// 架線下の場合、
		}else if(pos == KSpriteGroupT55.DOWN){

			// イメージを設定
			setImage(3);

			// 座標を設定
			super.setLayoutX(xDefault);
			super.setLayoutY(-183);

			// 方向が設定されている場合、
			if(strPlace != null){

				// 右の場合、
				if("R".equals(strPlace)){

					// 座標を設定
					xDefault = xDefault + 210;
					super.setLayoutX(xDefault);

				}

			} // end if

		}

		// サイズ設定
		super.setFitWidth(this.getWidthNow());
		super.setFitHeight(this.getHeightNow());

	} // end KSpriteT55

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

		// 架線上 または 架線横 の場合、
		if(pos == KSpriteGroupT55.UP || pos == KSpriteGroupT55.SIDE){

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

					// 現在の場所を保持
					xNow = super.getLayoutX();

				}

			// フェーズが2の場合、
			}else if(phase == 2){

				// 時間＋１
				time++;

				// ブルブル揺らす
				super.setLayoutX(xNow + (time % 8) / 2);

				// 1.0秒
				if(time >= 60){

					// フェーズを3へ
					phase = 3;

					// 時間を初期化
					time = 0;

					// 架線上 の場合、
					if(pos == KSpriteGroupT55.UP || pos == KSpriteGroupT55.SIDE){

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

				// 架線上の場合、
				if(pos == KSpriteGroupT55.UP){

					// 座標を補正
					super.setLayoutX(xNow + time / 2);

				// 架線横の場合、
				}else if(pos == KSpriteGroupT55.SIDE){

					// 座標を補正
					super.setLayoutX(xNow + time / 2.8d);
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

		} // end if 架線上 または 架線横 の場合

		// 架線横 の場合、
		if(pos == KSpriteGroupT55.SIDE){

			// フェーズが0の場合、
			if(phase == 0){

				// 時間＋１
				time++;

				// 時間が5秒の場合、
				if(time > 300){

					// 左の場合、
					if("L".equals(strLR)){
						// X座標＋0.5
						super.setLayoutX(super.getLayoutX() + 0.5);

					// 右の場合、
					}else{
						// X座標−0.5
						super.setLayoutX(super.getLayoutX() - 0.5);

					} // end if

				} // end if 時間が３秒の場合

			} // end if フェーズが0の場合

		} // end if 架線横 の場合

		//
		// 自機当たり判定
		//

		// 架線中 または 架線横 の場合、
		// または 架線上でフェーズが3の場合、
		if(pos == KSpriteGroupT55.CENTER || pos == KSpriteGroupT55.SIDE ||
						pos == KSpriteGroupT55.UP && phase == 3){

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

		// 架線上の場合、
		if(pos == KSpriteGroupT55.UP){

			// フェーズが3の場合、
			if(phase == 3){

				// 当たり判定をする
				return true;

			// フェーズが2以外の場合、
			}else{

				// 当たり判定をしない
				return false;

			}

		// 架線中の場合、
		}else if(pos == KSpriteGroupT55.CENTER){

			// 当たり判定をする
			return true;

		// 架線横の場合、
		}else if(pos == KSpriteGroupT55.SIDE){

			// 当たり判定をする
			return true;

		// 架線下の場合、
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

		// 架線中の場合、
		if(pos == KSpriteGroupT55.CENTER){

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
			spriteGroup.removeSprite(this);

		// 架線横の場合、
		}else if(pos == KSpriteGroupT55.SIDE){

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

		} // end if 架線横の場合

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
