import java.util.*;

/**
 * 敵５６ KA-SK SKKエンタープライズ
 */
public class KSpriteGroupT56 extends KSpriteGroup implements KConstant {

	/** フェーズ */
	private static final int		MOVE_0			= 0;
	private static final int		ATTACK_1		= 1;
	private static final int		ATTACK_2		= 2;

	/** 速度 */
	private			int				MY				= 1;

	/** フェーズ */
	private			int				phase			= 0;

	/** 空母 */
	private			KSpriteT56		spriteT56		= null;

	/** ハッチ */
	private			KSpriteT57		spriteT57_0		= null;

	/** 艦橋 */
	private			KSpriteT57		spriteT57_1		= null;

	/** CPU0 */
	private			KSpriteT57		spriteT57_2		= null;

	/** CPU1 */
	private			KSpriteT57		spriteT57_3		= null;

	/** レーザー１一覧 */
	private			KSpriteT31[]	spriteT31s		= null;

	/**
	 * コンストラクタ
	 * @param panel KPanel
	 */
	public KSpriteGroupT56(KPanel panel){

		super(panel);

		//
		// 空母
		//

		// スプライトを生成
		spriteT56 = new KSpriteT56(super.getKPanel(), this);

		// 位置を設定
		spriteT56.setLayoutX(WIDTH / 2 - spriteT56.getFitWidth() / 2);
		spriteT56.setLayoutY(-spriteT56.getFitHeight());

		// スプライトを追加
		super.getKPanel().addSprite(LAYOUT_JIMEN_1, spriteT56);

		//
		// ハッチ
		//

		// スプライトを生成
		spriteT57_0 = new KSpriteT57(super.getKPanel(), 0);

		// 位置を設定
		spriteT57_0.setLayoutX(WIDTH / 2 - spriteT57_0.getFitWidth() / 2);
		spriteT57_0.setLayoutY(-640);

		// スプライトを追加
		super.getKPanel().addSprite(LAYOUT_JIMEN_1, spriteT57_0);

		//
		// 艦橋
		//

		// スプライトを生成
		spriteT57_1 = new KSpriteT57(super.getKPanel(), 1);

		// 位置を設定
		spriteT57_1.setLayoutX(WIDTH / 2 - spriteT57_1.getFitWidth() / 2);
		spriteT57_1.setLayoutY(-1168);

		// スプライトを追加
		super.getKPanel().addSprite(LAYOUT_JIMEN_1, spriteT57_1);

		//
		// CPU0
		//

		// スプライトを生成
		spriteT57_2 = new KSpriteT57(super.getKPanel(), 2);

		// 位置を設定
		spriteT57_2.setLayoutX(WIDTH / 2 - spriteT57_2.getFitWidth() / 2);
		spriteT57_2.setLayoutY(-1600);

		// スプライトを追加
		super.getKPanel().addSprite(LAYOUT_JIMEN_1, spriteT57_2);

		//
		// CPU1
		//

		// スプライトを生成
		spriteT57_3 = new KSpriteT57(super.getKPanel(), 3);

		// 位置を設定
		spriteT57_3.setLayoutX(WIDTH / 2 - spriteT57_3.getFitWidth() / 2);
		spriteT57_3.setLayoutY(-1792);

		// スプライトを追加
		super.getKPanel().addSprite(LAYOUT_JIMEN_1, spriteT57_3);

		//
		// レーザー１
		//

		// レーザー１一覧を生成
		spriteT31s = new KSpriteT31[2];

		// レーザー１一覧の件数分、ループ
		for(int i = 0; i < 2; i++){

			// レーザー１を生成
			KSpriteT31 spriteT31 = new KSpriteT31(super.getKPanel());

			// レーザー１一覧に設定
			spriteT31s[i] = spriteT31;

			// 位置を設定
			spriteT31.setLayoutX(WIDTH / 2 - spriteT31.getFitWidth() / 2  - 112 + (i % 2) * 224);
			spriteT31.setLayoutY(-544);

			// スプライトを追加
			super.getKPanel().addSprite(LAYOUT_JIMEN_1, spriteT31);

		} // end for レーザー１一覧の件数分、ループ

	} // end KSpriteGroupT56

	/**
	 * 実行
	 * <pre>
	 * 当オブジェクトのふるまいを決定します。
	 * <pre>
	 */
	public void run(){

		// 座標を取得
		double ySpriteT56 = spriteT56.getLayoutY();
		double ySpriteT57_0 = spriteT57_0.getLayoutY();
		double ySpriteT57_1 = spriteT57_1.getLayoutY();
		double ySpriteT57_2 = spriteT57_2.getLayoutY();
		double ySpriteT57_3 = spriteT57_3.getLayoutY();

		// 座標を計算
		ySpriteT56 = ySpriteT56 + MY;
		ySpriteT57_0 = ySpriteT57_0 + MY;
		ySpriteT57_1 = ySpriteT57_1 + MY;
		ySpriteT57_2 = ySpriteT57_2 + MY;
		ySpriteT57_3 = ySpriteT57_3 + MY;

		// 座標を設定
		spriteT56.setLayoutY(ySpriteT56);
		spriteT57_0.setLayoutY(ySpriteT57_0);
		spriteT57_1.setLayoutY(ySpriteT57_1);
		spriteT57_2.setLayoutY(ySpriteT57_2);
		spriteT57_3.setLayoutY(ySpriteT57_3);

		// 画面の外に出た場合、スプライトを消す
		if(ySpriteT56 > HEIGHT){
			spriteT56.removeSprite();
		}
		if(ySpriteT57_0 > HEIGHT){
			spriteT57_0.removeSprite();
		}
		if(ySpriteT57_1 > HEIGHT){
			spriteT57_1.removeSprite();
		}
		if(ySpriteT57_2 > HEIGHT){
			spriteT57_2.removeSprite();
		}
		if(ySpriteT57_3 > HEIGHT){
			spriteT57_3.removeSprite();
		}

		// レーザー１一覧の件数分、ループ
		for(int i = 0; i < 2; i++){

			// レーザー１を取得
			KSpriteT31 spriteT31 = spriteT31s[i];

			// 座標を取得
			double ySpriteT31 = spriteT31.getLayoutY();
			// 座標を計算
			ySpriteT31 = ySpriteT31 + MY;
			// 座標を設定
			spriteT31.setLayoutY(ySpriteT31);

			// 画面の外に出た場合、
			if(ySpriteT31 > HEIGHT){
				// スプライトを消す
				spriteT31.removeSprite();
			}

		} // end for レーザー１一覧の件数分、ループ

		// フェーズを変更
		if(ySpriteT56 > 500){
			phase = 99;
		}else if(ySpriteT57_1 > -160){
			phase = ATTACK_2;
		}else if(ySpriteT57_0 > -32){
			phase = ATTACK_1;
		} // end if フェーズを変更

		// 出撃１の場合 かつ ハッチが破壊されていない場合、
		if(phase == ATTACK_1 && !spriteT57_0.isBomb()){

			// 時間がきた場合、
			if(time % 30 == 0){

				//
				// DCファイター出撃
				//

				// スプライトを生成
				KSpriteT16 spriteT16_L = new KSpriteT16(super.getKPanel());
				// 座標設定
				spriteT16_L.setLayoutX(WIDTH / 2 - 48);
				spriteT16_L.setLayoutY(ySpriteT57_0 + 96);
				// スプライトを追加
				super.getKPanel().addSprite(LAYOUT_TEKI, spriteT16_L);

				// スプライトを生成
				KSpriteT16 spriteT16_R = new KSpriteT16(super.getKPanel());
				// 座標設定
				spriteT16_R.setLayoutX(WIDTH / 2 + 16);
				spriteT16_R.setLayoutY(ySpriteT57_0 + 96);
				// スプライトを追加
				super.getKPanel().addSprite(LAYOUT_TEKI, spriteT16_R);

			} // end if 時間がきた場合

		// 出撃１の場合 かつ ハッチが破壊されていない場合、
		}else if(phase == ATTACK_2 && !spriteT57_1.isBomb()){

			// 時間がきた場合、
			if(time % 30 == 0){

				//
				// DCファイター出撃
				//

				// スプライトを生成
				KSpriteT16 spriteT16_L = new KSpriteT16(super.getKPanel());
				// 座標設定
				spriteT16_L.setLayoutX(WIDTH / 2 - 48);
				spriteT16_L.setLayoutY(ySpriteT57_1 + 224);
				// スプライトを追加
				super.getKPanel().addSprite(LAYOUT_TEKI, spriteT16_L);

				// スプライトを生成
				KSpriteT16 spriteT16_R = new KSpriteT16(super.getKPanel());
				// 座標設定
				spriteT16_R.setLayoutX(WIDTH / 2 + 16);
				spriteT16_R.setLayoutY(ySpriteT57_1 + 224);
				// スプライトを追加
				super.getKPanel().addSprite(LAYOUT_TEKI, spriteT16_R);

			} // end if 時間がきた場合

		} // end if

	} // end run

	/**
	 * スプライト削除
	 * <pre>
	 * スプライトグループで管理しているスプライトを削除します。
	 * <pre>
	 */
	public void removeSprite(){

	} // end removeSprite

}
