import java.util.List;
import javafx.scene.image.Image;

/**
 * 敵３５ ??-?? フェニックス
 */
public class KSpriteT35 extends KSpriteT00 implements KConstant {

	/** 攻撃パターン */
	public static final int		STARTING			= KSpriteGroupT35.STARTING;
	public static final int		WAITING				= KSpriteGroupT35.WAITING;
	public static final int		RETURN				= KSpriteGroupT35.RETURN;
	public static final int		RUSH_1				= KSpriteGroupT35.RUSH_1;
	public static final int		RUSH_2				= KSpriteGroupT35.RUSH_2;
	public static final int		FIRE_1				= KSpriteGroupT35.FIRE_1;
	public static final int		BEAM				= KSpriteGroupT35.BEAM;
	public static final int		FIRE_2				= KSpriteGroupT35.FIRE_2;
	public static final int		HAKAI_WAITING		= KSpriteGroupT35.HAKAI_WAITING;
	public static final int		HAKAI				= KSpriteGroupT35.HAKAI;
	public static final int		HAKAI_ALL_1_WAITING	= KSpriteGroupT35.HAKAI_ALL_1_WAITING;
	public static final int		HAKAI_ALL_1			= KSpriteGroupT35.HAKAI_ALL_1;
	public static final int		HAKAI_ALL_2_WAITING	= KSpriteGroupT35.HAKAI_ALL_2_WAITING;
	public static final int		HAKAI_ALL_2			= KSpriteGroupT35.HAKAI_ALL_2;

	/** 真ん中 */
	protected static final int	X			= 268;
	protected static final int	Y			= 32;

	/** 位置 */
	public static final int[][]	POS			= new int[][]{
		{    0,  0},
		{  -22, 22},
		{   22, 22},
		{  -44, 32},
		{   44, 32},
		{  -66, 40},
		{   66, 40},
		{  -84, 50},
		{   84, 50},
		{  -98, 56},
		{   98, 56},
		{ -108, 40},
		{  108, 40},
		{ -116, 24},
		{  116, 24},
		{ -124, 12},
		{  124, 12},
		{    0, 22},
		{    0, 30},
		{    0, 40},
		{    0, 50},
		{    0, 60},
		{    0, 70}
	};

	/** 位置 */
	private		int					pos			= 0;

	/** 時間 */
	private		int					time		= 0;

	/** 攻撃パターン */
	private		int					pattern		= STARTING;

	/** 被弾数 */
	private		int					hidan		= 0;

	/** スプライトグループ */
	private		KSpriteGroupT35		spriteGroup	= null;

	/** 移動量 */
	private		double				mX 			= 0d;
	private		double				mY 			= 0d;

	/**
	 * イメージ初期化
	 * <pre>
	 * イメージの取り込みを行います。
	 * </pre>
	 */
	public static void initImage() {

		Image imageT35_00 = null;
		Image imageT35_01 = null;

		imageT35_00 = KImage.getImage("image/imageT35_00.gif");
		imageT35_01 = KImage.getImage("image/imageT35_01.gif");

		KSpriteT35.setImage(KSpriteT35.class, new Image[]{
			imageT35_00,
			imageT35_01
		});

	} // end initImage

	/**
	 * コンストラクタ
	 * @param panel KPanel
	 * @param pos 位置 0から2で指定
	 */
	public KSpriteT35(KPanel panel, int pos, KSpriteGroupT35 spriteGroup){

		super(panel);

		// 位置を保持
		this.pos = pos;

		// スプライトグループを保持
		this.spriteGroup = spriteGroup;

		// 位置を設定
		super.setLayoutX(POS[pos][0] + X);
		super.setLayoutY(POS[pos][1] + Y);

	} // end KSpriteT35

	/**
	 * 実行
	 * <pre>
	 * 当オブジェクトのふるまいを決定します。
	 * <pre>
	 */
	public void run(){

		// 親クラスを実行する
		super.run();

		// 時間＋１
		time++;

		// 位置取得
		double x = super.getLayoutX();
		double y = super.getLayoutY();

		// 攻撃パターン
		switch(pattern){

			// 出撃
			case STARTING:

				// 縮小拡大
				super.setScaleX(time / 1500d);
				super.setScaleY(time / 1500d);

				// １倍まできたら、
				if(time >= 1500){

					// パターン初期化
					pattern = WAITING;

					// スプライトグループに実行完了を伝える
					spriteGroup.comp();

				}

				// ブレイク
				break;

			// 所定の位置まで戻る
			case RETURN:

				// 初期化時、
				if(time == 1){

					// 位置を初期化
					super.setLayoutX(POS[pos][0] + X);
					super.setLayoutY(POS[pos][1] + Y - 200);

					// リターン
					return;

				}

				// 移動
				y = y + 2;

				// 位置設定
				super.setLayoutY(y);

				// 所定位置までたどりついたら、
				if(y >= POS[pos][1] + Y){

					// パターン初期化
					pattern = WAITING;

					// スプライトグループに実行完了を伝える
					spriteGroup.comp();

				}

				// ブレイク
				break;

			// 突撃１
			case RUSH_1:

				// 1.0秒
				if(time < 60){

					// 移動
					x = x + POS[pos][0] / 100d;
					y = y + (POS[pos][1] - 100) / 100d;

					// 位置設定
					super.setLayoutX(x);
					super.setLayoutY(y);

				// 1.0秒
				}else{

					// 移動
					y = y + 10;

					// 位置設定
					super.setLayoutY(y);

					// 下までたどりついたら、
					if(y > HEIGHT){

						// 場所を移動（しないと、当たってしまう）
						y = HEIGHT + 100;

						// 位置設定
						super.setLayoutY(y);

						// パターン初期化
						pattern = WAITING;

						// スプライトグループに実行完了を伝える
						spriteGroup.comp();

					} // end if 下までたどりついたら

				} // end if

				// ブレイク
				break;

			// 突撃２
			case RUSH_2:

				// 初期化タイミング
				if(time == 1){

					// 自機を取得
					KSpriteShip spriteShip = ((KCtrlSKK)panel.getKCtrl()).getSpriteShip();

					double dx = spriteShip.getLayoutX() - x + Math.random() * 256 - 128;
					double dy = spriteShip.getLayoutY() - y;

					// 距離を計算
					double dxdy = Math.sqrt(dx * dx + dy * dy);

					// 到達までの時間を取得
					double doubleTime = dxdy / 8;

					// XY方向の速さを取得
					mX = dx / doubleTime;
					mY = dy / doubleTime;

					// 時間をずらす
					this.time = (int)(Math.random() * 90) + 1;

				}

				// 時間が来たら、
				if(this.time > 90){

					// 移動
					x = x + mX;
					y = y + mY;

					// 画面の外に出た場合、
					if(x < -super.getWidth() || x > WIDTH || y < -super.getHeight() || y > HEIGHT){

						// 場所を移動（しないと、当たってしまう）
						y = HEIGHT + 100;

						// パターン初期化
						pattern = WAITING;

						// スプライトグループに実行完了を伝える
						spriteGroup.comp();

					}

					super.setLayoutX(x);
					super.setLayoutY(y);

				} // end if 時間が来たら

				// ブレイク
				break;

			// 炎攻撃
			case FIRE_1:

				// 時間が来たら
				if(time == 1 || time == 31 || time == 61){

					// 炎発射
					KSpriteT9D spriteT9D = new KSpriteT9D(super.getKPanel(), this, pos);
					super.getKPanel().addSprite(LAYOUT_TEKI, spriteT9D);

					// 最後の時間の場合、
					if(time == 61){

						// パターン初期化
						pattern = WAITING;

						// スプライトグループに実行完了を伝える
						spriteGroup.comp();

					} // end if 最後の時間の場合

				} // end if  時間が来たら

				// ブレイク
				break;

			// ビーム
			case BEAM:
			// 火炎放射の場合
			case FIRE_2:

				// 何もしない

				// ブレイク
				break;

			// 破壊
			case HAKAI:

				// ランダムに
				if(Math.random() < 0.02){

					// スプライトを生成
					KSpriteT00 spriteT00 = new KSpriteT00(super.getKPanel());

					// 大きさを調整
					spriteT00.setFitWidth(64);
					spriteT00.setFitHeight(64);

					// 配置
					spriteT00.setLayoutX(this.getLayoutX());
					spriteT00.setLayoutY(this.getLayoutY());

					// 爆発アニメーション時間間隔設定
					spriteT00.setTimeIntervalBomb(2);

					// スプライトを追加
					super.getKPanel().addSprite(LAYOUT_TEKI, spriteT00);

					// いきなり爆発
					spriteT00.bomb();

				} // end if

				// ブレイク
				break;

			// 一気に破壊
			case HAKAI_ALL_1:

				// 時間が来たら
				if(time == 1){

					// スプライトを生成
					KSpriteT00 spriteT00 = new KSpriteT00(super.getKPanel());

					// 大きさを調整
					spriteT00.setFitWidth(128);
					spriteT00.setFitHeight(128);

					// 配置
					spriteT00.setLayoutX(this.getLayoutX() - 32);
					spriteT00.setLayoutY(this.getLayoutY() - 32);

					// 爆発アニメーション時間間隔設定
					spriteT00.setTimeIntervalBomb(15);

					// スプライトを追加
					super.getKPanel().addSprite(LAYOUT_TEKI, spriteT00);

					// いきなり爆発
					spriteT00.bomb();

				// 時間が来たら
				}else if(time == 61){

					// スプライトを削除
					super.removeSprite();

				}

				// ブレイク
				break;

			// デフォルト
			default:

				// ブレイク
				break;

		} // end switch 攻撃パターン

	} // end run

	/**
	 * 攻撃パターン設定
	 * @param pattern 攻撃パターン
	 */
	public void setPattern(int pattern){

		// 攻撃パターン設定
		this.pattern = pattern;

		// 時間を初期化
		this.time = 0;

	} // end setPattern

	/**
	 * イメージ設定
	 * @imagePhase イメージフェーズ
	 */
	public void setImage(int imagePhase){

		// 爆発している場合、
		if(isBomb()){
			// リターン
			return;
		}

		// スーパークラスを呼び出す
		super.setImage(imagePhase);

	} // end setImage

	/**
	 * 爆発
	 */
	public void bomb(){

		// 被弾数＋１
		hidan++;

		// スプライトグループに被弾を通知
		spriteGroup.hidan();

	} // end bomb

	/**
	 * 当たり判定
	 * @return true：する ／ false：しない
	 */
	public boolean isHanteiAtari(){

		// 攻撃パターンが出撃中の場合、
		if(pattern == STARTING){
			// しない
			return false;
		}

		// する
		return true;

	} // end isHanteiAtari

}
