import javafx.scene.image.Image;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/**
 * フェニックス−最後
 */
public class KCanvasT35Last extends KCanvas implements KConstant {

	/** 時間 */
	private		int			time				= 0;

	/** 前景色 */
	private		Color[]		colorForegrounds	= {
		Color.color( 0.1, 0.1, 0.0, 0.5),
		Color.color( 0.2, 0.2, 0.0, 0.5),
		Color.color( 0.3, 0.3, 0.0, 0.5),
		Color.color( 0.4, 0.4, 0.0, 0.5),
		Color.color( 0.5, 0.5, 0.0, 0.5),
		Color.color( 0.6, 0.6, 0.0, 0.5),
		Color.color( 0.7, 0.7, 0.0, 0.5),
		Color.color( 0.8, 0.8, 0.0, 0.5),
		Color.color( 0.8, 0.8, 0.0, 0.5),
		Color.color( 0.8, 0.8, 0.0, 0.5),
		Color.color( 0.8, 0.8, 0.0, 0.5),
		Color.color( 0.8, 0.8, 0.0, 0.5),
		Color.color( 0.7, 0.7, 0.0, 0.5),
		Color.color( 0.6, 0.6, 0.0, 0.5),
		Color.color( 0.6, 0.6, 0.0, 0.5),
		Color.color( 0.5, 0.5, 0.0, 0.5),
		Color.color( 0.4, 0.4, 0.0, 0.5),
		Color.color( 0.3, 0.3, 0.0, 0.5),
		Color.color( 0.2, 0.2, 0.0, 0.5),
		Color.color( 0.1, 0.1, 0.0, 0.5)
	};

	/**
	 * コンストラクタ
	 */
	public KCanvasT35Last(KPanel panel){

		super(panel, WIDTH, HEIGHT);

	}

	/**
	 * 初期化
	 * <pre>
	 * 時間を戻します。
	 * </pre>
	 */
	public void init(){

	} // end init

	/**
	 * 実行
	 * <pre>
	 * 当オブジェクトのふるまいを決定します。
	 * 継承先で定義をしてください。
	 * <pre>
	 */
	public void run(){

		// 時間＋１
		time++;

		// GraphicsContextを取得
		GraphicsContext gc = super.getGraphicsContext2D();

		// クリア
		gc.clearRect(0, 0, WIDTH, HEIGHT);

		// 表示し終わったら、
		if(time / 18 >= colorForegrounds.length){

			// リターン
			return;

		}

		// 33%の確率で
		if(time % 3 == 0){

			// リターン
			return;

		}

		// 色
		gc.setFill(this.colorForegrounds[time / 18]);

		// 塗りつぶし
		gc.fillRect(0, 0, WIDTH, HEIGHT);

	} // end paint

}
